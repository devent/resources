package com.anrisoftware.resources.api;

import java.util.ResourceBundle;

/**
 * <p>
 * Associated a resource bundle with an resources map.
 * </p>
 * <p>
 * Lazy create a new resources map for a new resource bundle.
 * </p>
 * 
 * @author Erwin Mueller, erwin.mueller@deventm.org
 * @since 1.2
 */
public interface BundlesMap<ResourceType extends Resource> {

	/**
	 * <p>
	 * Returns the resources map for the specified resource bundle.
	 * </p>
	 * <p>
	 * If no resources map is found for the specified resource bundle a new map
	 * should be created.
	 * </p>
	 * 
	 * @param baseName
	 *            the base name {@link String} of the resource bundle.
	 * 
	 * @param bundle
	 *            the {@link ResourceBundle}.
	 * 
	 * @return the {@link ResourcesMap} for the resource bundle.
	 */
	ResourcesMap<ResourceType> getResources(String baseName,
			ResourceBundle bundle);

}
