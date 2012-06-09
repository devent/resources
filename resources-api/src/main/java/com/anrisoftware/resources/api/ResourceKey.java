package com.anrisoftware.resources.api;

import java.io.Serializable;

/**
 * The key to identify a resource.
 * 
 * @author Erwin Mueller, erwin.mueller@deventm.org
 * @since 1.2
 */
public interface ResourceKey extends Serializable {

	@Override
	int hashCode();

	@Override
	boolean equals(Object obj);
}
