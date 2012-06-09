package com.anrisoftware.resources.api;

/**
 * Factory to create a new resources map.
 * 
 * @author Erwin Mueller, erwin.mueller@deventm.org
 * @since 1.2
 */
public interface ResourcesMapFactory {

	/**
	 * Creates a new {@link ResourcesMap}.
	 */
	ResourcesMap<?> create();
}
