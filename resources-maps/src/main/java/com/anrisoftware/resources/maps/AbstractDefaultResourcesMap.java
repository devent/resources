package com.anrisoftware.resources.maps;

import static com.google.common.collect.Maps.newHashMap;

import java.util.Map;

import com.anrisoftware.resources.api.Resource;
import com.anrisoftware.resources.api.ResourceKey;

/**
 * Stores the resources in the Java hash map.
 * 
 * @author Erwin Mueller, erwin.mueller@deventm.org
 * @since 1.0
 */
public abstract class AbstractDefaultResourcesMap<ResourceType extends Resource>
		extends AbstractResourcesMap<ResourceType> {

	private final Map<ResourceKey, ResourceType> map;

	/**
	 * Creates the resources map.
	 */
	public AbstractDefaultResourcesMap() {
		this.map = newHashMap();
	}

	@Override
	protected void put(ResourceKey key, ResourceType resource) {
		map.put(key, resource);
	}

	@Override
	public ResourceType getResource(ResourceKey key) {
		return map.get(key);
	}

	@Override
	public boolean haveResource(ResourceKey key) {
		return map.containsKey(key);
	}

	@Override
	public String toString() {
		return map.toString();
	}

}
