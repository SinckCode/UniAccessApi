package org.lasalle.uniaccess.rest;

import com.google.gson.Gson;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import org.lasalle.uniaccess.controller.ControllerStaff;
import org.lasalle.uniaccess.model.Staff;

@Path("staff")
public class RestStaff {

    private final Gson gson = new Gson();

    @GET
    @Path("getAll")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll() {
        try {
            ControllerStaff cs = new ControllerStaff();
            List<Staff> lista = cs.getAll();
            return Response.ok(gson.toJson(lista)).build();
        } catch (Exception e) {
            return Response.status(500).entity("{\"error\":\"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("get/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getById(@PathParam("id") int id) {
        try {
            ControllerStaff cs = new ControllerStaff();
            Staff s = cs.getById(id);
            if (s == null) {
                return Response.status(404).entity("{\"error\":\"Staff no encontrado\"}").build();
            }
            return Response.ok(gson.toJson(s)).build();
        } catch (Exception e) {
            return Response.status(500).entity("{\"error\":\"" + e.getMessage() + "\"}").build();
        }
    }

    @POST
    @Path("save")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response save(String json) {
        try {
            Staff s = gson.fromJson(json, Staff.class);
            ControllerStaff cs = new ControllerStaff();
            s = cs.save(s);
            return Response.ok(gson.toJson(s)).build();
        } catch (Exception e) {
            return Response.status(500).entity("{\"error\":\"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("update")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response update(String json) {
        try {
            Staff s = gson.fromJson(json, Staff.class);
            ControllerStaff cs = new ControllerStaff();
            s = cs.update(s);
            return Response.ok(gson.toJson(s)).build();
        } catch (Exception e) {
            return Response.status(500).entity("{\"error\":\"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("delete/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response delete(@PathParam("id") int id) {
        try {
            ControllerStaff cs = new ControllerStaff();
            boolean deleted = cs.delete(id);
            if (deleted) {
                return Response.ok("{\"message\":\"Staff eliminado\"}").build();
            }
            return Response.status(404).entity("{\"error\":\"Staff no encontrado\"}").build();
        } catch (Exception e) {
            return Response.status(500).entity("{\"error\":\"" + e.getMessage() + "\"}").build();
        }
    }
}
