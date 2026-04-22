package com.aemunified.core.models;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;



@Model(adaptables = Resource.class,defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class Author {
    @ValueMapValue
    private String name;

    @ValueMapValue
    private String lastName;

    public String getName() {

        return name;
    }

    public String getLastName() {
        return lastName;
    }
}


