package com.assaabloy.mobilekeys.common.tools;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class ManifestAttributeMissingException extends RuntimeException {
    public ManifestAttributeMissingException(ManifestReader.Attribute attribute) {
        StringBuilder sb = new StringBuilder("Manifest file is missing required attribute: ");
        sb.append(attribute.key());
        super(sb.toString());
    }
}
