package com.assaabloy.seos.access.domain;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public enum InterfacePermission implements Permission {
    ALWAYS_ACCESS_CONTACT((byte) -95),
    ALWAYS_ACCESS_CONTACTLESS((byte) -94),
    ALWAYS_ACCESS((byte) -93);

    private byte dataReferenceQualifier;

    InterfacePermission(byte b) {
        this.dataReferenceQualifier = b;
    }

    static InterfacePermission parseValue(byte b) {
        for (InterfacePermission interfacePermission : values()) {
            if (interfacePermission.dataReferenceQualifier == b) {
                return interfacePermission;
            }
        }
        throw new EnumConstantNotPresentException(InterfacePermission.class, "Missing permission with data reference qualifier: ".concat(String.valueOf((int) b)));
    }

    @Override // com.assaabloy.seos.access.domain.Permission
    public final byte dataReferenceQualifier() {
        return this.dataReferenceQualifier;
    }
}
