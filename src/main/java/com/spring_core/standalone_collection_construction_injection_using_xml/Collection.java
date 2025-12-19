package com.spring_core.standalone_collection_construction_injection_using_xml;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class Collection {
    private List<String> names;
    private Set<String> phones;
    private Map<String,String> courseWithFeeStructure;
    private Properties properties;

    public Collection() {
    }

    public Collection(List<String> names, Set<String> phones, Map<String, String> courseWithFeeStructure, Properties properties) {
        this.names = names;
        this.phones = phones;
        this.courseWithFeeStructure = courseWithFeeStructure;
        this.properties = properties;
    }

    @Override
    public String toString() {
        return "Collection{" +
                "names=" + names +
                ", phones=" + phones +
                ", courseWithFeeStructure=" + courseWithFeeStructure +
                ", properties=" + properties +
                '}';
    }
}
