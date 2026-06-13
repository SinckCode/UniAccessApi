package org.lasalle.uniaccess.rest;

import com.google.gson.Gson;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import org.lasalle.uniaccess.controller.ControllerDirectivo;
import org.lasalle.uniaccess.model.Directivo;

@Path("directivos")
public class RestDirectivo {

    private final Gson gson = new Gson();

    @GET
    @Path("getAll")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll() {
        try {
            ControllerDirectivo cd = new ControllerDirectivo();
            List<Directivo> lista = cd.getAll();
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
            ControllerDirectivo cd = new ControllerDirectivo();
            Directivo d = cd.getById(id);
            if (d == null) {
                return Response.status(404).entity("{\"error\":\"Directivo no encontrado\"}").build();
            }
            return Response.ok(gson.toJson(d)).build();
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
            Directivo d = gson.fromJson(json, Directivo.class);
            ControllerDirectivo cd = new ControllerDirectivo();
            d = cd.save(d);
            return Response.ok(gson.toJson(d)).build();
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
            Directivo d = gson.fromJson(json, Directivo.class);
            ControllerDirectivo cd = new ControllerDirectivo();
            d = cd.update(d);
            return Response.ok(gson.toJson(d)).build();
        } catch (Exception e) {
            return Response.status(500).entity("{\"error\":\"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("delete/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response delete(@PathParam("id") int id) {
        try {
            ControllerDirectivo cd = new ControllerDirectivo();
            boolean deleted = cd.delete(id);
            if (deleted) {
                return Response.ok("{\"message\":\"Directivo eliminado\"}").build();
            }
            return Response.status(404).entity("{\"error\":\"Directivo no encontrado\"}").build();
        } catch (Exception e) {
            return Response.status(500).entity("{\"error\":\"" + e.getMessage() + "\"}").build();
        }
    }
}
