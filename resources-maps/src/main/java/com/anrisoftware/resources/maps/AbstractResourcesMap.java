package com.anrisoftware.resources.maps;

import javax.inject.Inject;

import com.anrisoftware.resources.api.Resource;
import com.anrisoftware.resources.api.ResourceKey;
import com.anrisoftware.resources.api.ResourcesException;
import com.anrisoftware.resources.api.ResourcesMap;

/**
 * Implements the basic operation of putting the resource in a map.
 * 
 * @author Erwin Mueller, erwin.mueller@deventm.org
 * @since 1.0
 */
public abstract class AbstractResourcesMap implements ResourcesMap {

	private AbstractResourcesMapLogger log;

	/**
	 * Injects the logger for the resources map.
	 * 
	 * @param logger
	 *            the {@link AbstractResourcesMapLogger}.
	 */
	@Inject
	public void setAbstractResourcesMapLogger(AbstractResourcesMapLogger logger) {
		this.log = logger;
	}

	@Override
	public void putResource(Resource resource) throws ResourcesException {
		ResourceKey key = getKey(resource);
		if (!haveResource(key)) {
			put(key, resource);
		} else {
			log.imageAlreadyInMap(resource);
		}
	}

	/**
	 * Put the specified resource in the map, identified by the key.
	 * 
	 * @param key
	 *            the {@link ResourceKey} of the resource.
	 * 
	 * @param resource
	 *            the {@link Resource}.
	 */
	protected abstract void put(ResourceKey key, Resource resource);

	/**
	 * Get the resource key for the specified resource.
	 * 
	 * @param resource
	 *            the {@link Resource}.
	 * 
	 * @return the {@link ResourceKey} for the resource.
	 */
	protected abstract ResourceKey getKey(Resource resource);

	@Override
	public abstract Resource getResource(ResourceKey key);

	@Override
	public abstract boolean haveResource(ResourceKey key);

}
