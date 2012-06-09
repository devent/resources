package com.anrisoftware.resources.api;

/**
 * Puts resource and retrieve them. The resources are identified by their key.
 * Resources with the key that are already in the map are not added.
 * 
 * @author Erwin Mueller, erwin.mueller@deventm.org
 * @since 1.2
 */
public interface ResourcesMap<ResourceType extends Resource> {

	/**
	 * <p>
	 * Add new resource to the map.
	 * </p>
	 * <p>
	 * If there is already a resource with the same key in the map, the resource
	 * will not be added.
	 * </p>
	 * 
	 * @param resource
	 *            the {@link Resource} that should be added.
	 */
	void putResource(ResourceType resource) throws ResourcesException;

	/**
	 * Returns the resource from the map with the specified key.
	 * 
	 * @param key
	 *            the {@link ResourceKey} of the resource.
	 * 
	 * @return the {@link Resource}, or <code>null</code> if no such resource
	 *         was found in the map.
	 */
	ResourceType getResource(ResourceKey key);

	/**
	 * Check if the resource with the specified key is in the map.
	 * 
	 * @param key
	 *            the {@link ResourceKey} of the resource.
	 * 
	 * @return <code>true</code> if the resource is in the map,
	 *         <code>false</code> otherwise.
	 */
	boolean haveResource(ResourceKey key);

}
