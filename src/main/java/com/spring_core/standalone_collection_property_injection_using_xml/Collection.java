package com.spring_core.standalone_collection_property_injection_using_xml;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class Collection {
    private List<String> names;
    private Set<String> phones;
    private Map<String,String> courseWithFeeStructure;
    private Properties properties;

    public List<String> getNames() {
        return names;
    }

    public void setNames(List<String> names) {
        this.names = names;
    }

    public Set<String> getPhones() {
        return phones;
    }

    public void setPhones(Set<String> phones) {
        this.phones = phones;
    }

    public Map<String, String> getCourseWithFeeStructure() {
        return courseWithFeeStructure;
    }

    public void setCourseWithFeeStructure(Map<String, String> courseWithFeeStructure) {
        this.courseWithFeeStructure = courseWithFeeStructure;
    }

    public Properties getProperties() {
        return properties;
    }

    public void setProperties(Properties properties) {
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
