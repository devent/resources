package com.anrisoftware.resources.binary.api;

import com.anrisoftware.resources.api.ResourcesMapFactory;

/**
 * Factory to create a new binary map.
 * 
 * @author Erwin Mueller, erwin.mueller@deventm.org
 * @since 1.1
 */
public interface BinariesMapFactory extends ResourcesMapFactory {

	/**
	 * Creates a new {@link BinariesMap}.
	 */
	@Override
	BinariesMap create();
}
