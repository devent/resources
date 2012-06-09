package com.anrisoftware.resources.binary.maps;

import com.anrisoftware.resources.api.BinaryResource;
import com.anrisoftware.resources.api.ResourceKey;
import com.anrisoftware.resources.binary.api.BinaryResourceKey;
import com.anrisoftware.resources.maps.AbstractDefaultResourcesMap;

/**
 * Stores the binary resources in the Java hash map.
 * 
 * @author Erwin Mueller, erwin.mueller@deventm.org
 * @since 1.0
 */
public class DefaultBinariesMap extends
		AbstractDefaultResourcesMap<BinaryResource> {

	@Override
	protected ResourceKey getKey(BinaryResource resource) {
		return new BinaryResourceKey(resource.getName(), baseName, locale);
	}

}
