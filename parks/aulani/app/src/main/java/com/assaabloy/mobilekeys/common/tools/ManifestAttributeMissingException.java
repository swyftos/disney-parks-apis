package com.assaabloy.mobilekeys.common.tools;

import com.android.tools.r8.GeneratedOutlineSupport;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ManifestAttributeMissingException extends RuntimeException {
    public ManifestAttributeMissingException(ManifestReader.Attribute attribute) {
        super(GeneratedOutlineSupport.outline1("Manifest file is missing required attribute: ").append(attribute.key()).toString());
    }
}
