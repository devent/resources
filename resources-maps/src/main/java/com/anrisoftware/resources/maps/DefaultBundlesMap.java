package com.anrisoftware.resources.maps;

import java.util.Map;
import java.util.ResourceBundle;

import com.anrisoftware.resources.api.BundlesMap;
import com.anrisoftware.resources.api.Resource;
import com.anrisoftware.resources.api.ResourcesMap;
import com.anrisoftware.resources.api.ResourcesMapFactory;
import com.google.common.collect.Maps;

/**
 * <p>
 * Uses Java hash map to store the binaries for each resource bundle.
 * </p>
 * 
 * @author Erwin Mueller, erwin.mueller@deventm.org
 * @since 1.0
 */
public class DefaultBundlesMap<ResourceType extends Resource> implements
		BundlesMap<ResourceType> {

	private final Map<ResourceBundle, ResourcesMap<ResourceType>> map;

	private final ResourcesMapFactory<ResourceType> factory;

	public DefaultBundlesMap(
			ResourcesMapFactory<ResourceType> resourcesMapFactory) {
		this.map = Maps.newHashMap();
		this.factory = resourcesMapFactory;
	}

	@Override
	public ResourcesMap<ResourceType> getResources(String baseName,
			ResourceBundle bundle) {
		ResourcesMap<ResourceType> resources = map.get(bundle);
		if (resources == null) {
			resources = factory.create();
			map.put(bundle, resources);
		}
		return resources;
	}

	@Override
	public String toString() {
		return map.toString();
	}
}
