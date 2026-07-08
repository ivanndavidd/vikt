package com.gdn.vikt.service;

import com.gdn.vikt.model.AppProperties;

import java.io.IOException;

/**
 * @author Rendi Januar
 */
public interface PropertiesService {

    void setupAppProperties();

    void updateAppProperties(AppProperties appProperties) throws IOException;
}
