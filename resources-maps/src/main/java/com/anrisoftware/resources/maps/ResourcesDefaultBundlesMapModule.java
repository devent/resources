package com.anrisoftware.resources.maps;

import com.anrisoftware.resources.api.BundlesMap;
import com.google.inject.AbstractModule;

/**
 * <p>
 * Binds the resources bundles maps.
 * </p>
 * <p>
 * This implementation is using Java hash map.
 * </p>
 * 
 * @author Erwin Mueller, erwin.mueller@deventm.org
 * @since 1.0
 */
public class ResourcesDefaultBundlesMapModule extends AbstractModule {

	@Override
	protected void configure() {
		bind(BundlesMap.class).to(DefaultBundlesMap.class);
	}

}
