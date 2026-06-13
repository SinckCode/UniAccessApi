package org.lasalle.uniaccess.rest;

import com.google.gson.Gson;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import org.lasalle.uniaccess.controller.ControllerCalificacion;
import org.lasalle.uniaccess.model.Calificacion;

@Path("calificaciones")
public class RestCalificacion {

    private final Gson gson = new Gson();

    @GET
    @Path("getAll")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll() {
        try {
            ControllerCalificacion cc = new ControllerCalificacion();
            List<Calificacion> lista = cc.getAll();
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
            ControllerCalificacion cc = new ControllerCalificacion();
            Calificacion c = cc.getById(id);
            if (c == null) {
                return Response.status(404).entity("{\"error\":\"Calificacion no encontrada\"}").build();
            }
            return Response.ok(gson.toJson(c)).build();
        } catch (Exception e) {
            return Response.status(500).entity("{\"error\":\"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("getByAlumno/{idAlumno}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getByAlumno(@PathParam("idAlumno") int idAlumno) {
        try {
            ControllerCalificacion cc = new ControllerCalificacion();
            List<Calificacion> lista = cc.getByAlumno(idAlumno);
            return Response.ok(gson.toJson(lista)).build();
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
            Calificacion c = gson.fromJson(json, Calificacion.class);
            ControllerCalificacion cc = new ControllerCalificacion();
            c = cc.save(c);
            return Response.ok(gson.toJson(c)).build();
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
            Calificacion c = gson.fromJson(json, Calificacion.class);
            ControllerCalificacion cc = new ControllerCalificacion();
            c = cc.update(c);
            return Response.ok(gson.toJson(c)).build();
        } catch (Exception e) {
            return Response.status(500).entity("{\"error\":\"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("delete/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response delete(@PathParam("id") int id) {
        try {
            ControllerCalificacion cc = new ControllerCalificacion();
            boolean deleted = cc.delete(id);
            if (deleted) {
                return Response.ok("{\"message\":\"Calificacion eliminada\"}").build();
            }
            return Response.status(404).entity("{\"error\":\"Calificacion no encontrada\"}").build();
        } catch (Exception e) {
            return Response.status(500).entity("{\"error\":\"" + e.getMessage() + "\"}").build();
        }
    }
}
