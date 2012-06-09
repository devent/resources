package com.anrisoftware.resources.maps;

import com.anrisoftware.globalpom.log.AbstractLogger;
import com.anrisoftware.resources.api.Resource;

/**
 * Logger messages for the {@link AbstractDefaultResourcesMap}.
 * 
 * @author Erwin Mueller, erwin.mueller@deventm.org
 * @since 1.0
 */
class AbstractResourcesMapLogger extends AbstractLogger {

	AbstractResourcesMapLogger() {
		super(AbstractDefaultResourcesMap.class);
	}

	void imageAlreadyInMap(Resource resource) {
		log.warn("The resource {} is already in the map.", resource);
	}

}
