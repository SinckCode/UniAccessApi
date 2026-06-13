package org.lasalle.uniaccess.rest;

import com.google.gson.Gson;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import org.lasalle.uniaccess.controller.ControllerMateria;
import org.lasalle.uniaccess.model.Materia;

@Path("materias")
public class RestMateria {

    private final Gson gson = new Gson();

    @GET
    @Path("getAll")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll() {
        try {
            ControllerMateria cm = new ControllerMateria();
            List<Materia> lista = cm.getAll();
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
            ControllerMateria cm = new ControllerMateria();
            Materia m = cm.getById(id);
            if (m == null) {
                return Response.status(404).entity("{\"error\":\"Materia no encontrada\"}").build();
            }
            return Response.ok(gson.toJson(m)).build();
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
            Materia m = gson.fromJson(json, Materia.class);
            ControllerMateria cm = new ControllerMateria();
            m = cm.save(m);
            return Response.ok(gson.toJson(m)).build();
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
            Materia m = gson.fromJson(json, Materia.class);
            ControllerMateria cm = new ControllerMateria();
            m = cm.update(m);
            return Response.ok(gson.toJson(m)).build();
        } catch (Exception e) {
            return Response.status(500).entity("{\"error\":\"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("delete/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response delete(@PathParam("id") int id) {
        try {
            ControllerMateria cm = new ControllerMateria();
            boolean deleted = cm.delete(id);
            if (deleted) {
                return Response.ok("{\"message\":\"Materia eliminada\"}").build();
            }
            return Response.status(404).entity("{\"error\":\"Materia no encontrada\"}").build();
        } catch (Exception e) {
            return Response.status(500).entity("{\"error\":\"" + e.getMessage() + "\"}").build();
        }
    }
}
