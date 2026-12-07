package com.sample


import ir.moke.microfox.api.http.annotation.Path
import ir.moke.orchestra.api.ModuleLogger
import ir.moke.orchestra.api.annotation.Rest

@Rest
@Path("/api/")
class BusinessResources {
    private static final ModuleLogger logger = ModuleLogger.getLogger(BusinessResources)

    @Path("/business")
    static String sayHello() {
        return "Business service called"
    }
}
