package org.acme.resteasyjackson;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.entites.Product;
import org.acme.repositories.ProductRepository;

import java.util.List;

@Path("/product")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductApi {

    @Inject
    ProductRepository pr;

    @GET
    public List<Product> list() {
        return pr.listProduct();
    }

    @GET
    @Path("/{id}")
    public Product getById(@PathParam("id") Long id) {
        return pr.findProduct(id);
    }

    @POST
    public Response add(Product p) {
        pr.createdProduct(p);
        return Response.ok().build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        Product product = pr.findProduct(id);
        if (product != null) {
            pr.deleteProduct(product);
            return Response.ok().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Product p) {
        try {
            Product existingProduct = pr.findProduct(id);
            if (existingProduct != null) {
                // Actualizar los campos del producto existente
                existingProduct.setCode(p.getCode());
                existingProduct.setName(p.getName());
                existingProduct.setDescription(p.getDescription());

                pr.updateProduct(existingProduct);
                return Response.ok(existingProduct).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND).build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
    }
}
