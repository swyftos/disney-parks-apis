package org.jivesoftware.smackx.xdata;

import org.jivesoftware.smack.packet.FullyQualifiedElement;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public interface FormFieldChildElement extends FullyQualifiedElement {
    default void checkConsistency(FormField.Builder<?, ?> builder) throws IllegalArgumentException {
    }

    default boolean isExclusiveElement() {
        return false;
    }

    default boolean mustBeOnlyOfHisKind() {
        return false;
    }

    default void validate(FormField formField) throws IllegalArgumentException {
    }

    default boolean requiresNoTypeSet() {
        return isExclusiveElement();
    }
}
