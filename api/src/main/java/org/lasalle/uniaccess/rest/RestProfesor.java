package org.lasalle.uniaccess.rest;

import com.google.gson.Gson;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import org.lasalle.uniaccess.controller.ControllerProfesor;
import org.lasalle.uniaccess.model.Profesor;

@Path("profesores")
public class RestProfesor {

    private final Gson gson = new Gson();

    @GET
    @Path("getAll")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll() {
        try {
            ControllerProfesor cp = new ControllerProfesor();
            List<Profesor> lista = cp.getAll();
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
            ControllerProfesor cp = new ControllerProfesor();
            Profesor p = cp.getById(id);
            if (p == null) {
                return Response.status(404).entity("{\"error\":\"Profesor no encontrado\"}").build();
            }
            return Response.ok(gson.toJson(p)).build();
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
            Profesor p = gson.fromJson(json, Profesor.class);
            ControllerProfesor cp = new ControllerProfesor();
            p = cp.save(p);
            return Response.ok(gson.toJson(p)).build();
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
            Profesor p = gson.fromJson(json, Profesor.class);
            ControllerProfesor cp = new ControllerProfesor();
            p = cp.update(p);
            return Response.ok(gson.toJson(p)).build();
        } catch (Exception e) {
            return Response.status(500).entity("{\"error\":\"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("delete/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response delete(@PathParam("id") int id) {
        try {
            ControllerProfesor cp = new ControllerProfesor();
            boolean deleted = cp.delete(id);
            if (deleted) {
                return Response.ok("{\"message\":\"Profesor eliminado\"}").build();
            }
            return Response.status(404).entity("{\"error\":\"Profesor no encontrado\"}").build();
        } catch (Exception e) {
            return Response.status(500).entity("{\"error\":\"" + e.getMessage() + "\"}").build();
        }
    }
}
