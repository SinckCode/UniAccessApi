package org.lasalle.uniaccess.rest;

import com.google.gson.Gson;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import org.lasalle.uniaccess.controller.ControllerAlumno;
import org.lasalle.uniaccess.model.Alumno;

@Path("alumnos")
public class RestAlumno {

    private final Gson gson = new Gson();

    @GET
    @Path("getAll")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll() {
        try {
            ControllerAlumno ca = new ControllerAlumno();
            List<Alumno> lista = ca.getAll();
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
            ControllerAlumno ca = new ControllerAlumno();
            Alumno a = ca.getById(id);
            if (a == null) {
                return Response.status(404).entity("{\"error\":\"Alumno no encontrado\"}").build();
            }
            return Response.ok(gson.toJson(a)).build();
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
            Alumno a = gson.fromJson(json, Alumno.class);
            ControllerAlumno ca = new ControllerAlumno();
            a = ca.save(a);
            return Response.ok(gson.toJson(a)).build();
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
            Alumno a = gson.fromJson(json, Alumno.class);
            ControllerAlumno ca = new ControllerAlumno();
            a = ca.update(a);
            return Response.ok(gson.toJson(a)).build();
        } catch (Exception e) {
            return Response.status(500).entity("{\"error\":\"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("delete/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response delete(@PathParam("id") int id) {
        try {
            ControllerAlumno ca = new ControllerAlumno();
            boolean deleted = ca.delete(id);
            if (deleted) {
                return Response.ok("{\"message\":\"Alumno eliminado\"}").build();
            }
            return Response.status(404).entity("{\"error\":\"Alumno no encontrado\"}").build();
        } catch (Exception e) {
            return Response.status(500).entity("{\"error\":\"" + e.getMessage() + "\"}").build();
        }
    }
}
