package com.anrisoftware.resources.binary.api;

import java.util.Locale;

import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

import com.anrisoftware.resources.api.ResourceKey;

@SuppressWarnings("serial")
public class BinaryResourceKey implements ResourceKey {

	private final int hashCode;

	public BinaryResourceKey(String name, String baseName, Locale locale) {
		this.hashCode = new HashCodeBuilder().append(name).append(baseName)
				.append(locale).hashCode();
	}

	@Override
	public String toString() {
		return new ToStringBuilder(this).append(hashCode).toString();
	}

	@Override
	public int hashCode() {
		return hashCode;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) {
			return false;
		}
		if (obj == this) {
			return true;
		}
		if (obj.getClass() != getClass()) {
			return false;
		}
		ResourceKey that = (ResourceKey) obj;
		return hashCode == that.hashCode();
	}

}
