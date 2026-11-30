package com.assaabloy.seos.access.util;

import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.internal.util.HexUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class SeosConstants {
    private static final byte[] SEOS_AID = HexUtils.toBytes("A0000004400001010001");
    private static final byte[] FILE_SYSTEM_AID = HexUtils.toBytes("A0000004400002010001");
    private static final byte[] MOBILE_KEYS_OID_ROOT = HexUtils.toBytes("2A8570811E10");
    private static final byte[] INIT_FILESYSTEM_PARAMS = HexUtils.toBytes("1F40 0A A0000004400002010001 00 0400 0400 00 0400");
    public static final SeosTag INS_CORE_ADMINISTRATION_PERMISSION_TAG = new SeosTag(6);
    public static final SeosTag ADD_REMOVE_ADF_PERMISSION_TAG = new SeosTag(97);

    private SeosConstants() {
    }

    public static byte[] getDefaultInitFilesystemParams() {
        byte[] bArr = INIT_FILESYSTEM_PARAMS;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public static byte[] getSeosAppletAid() {
        byte[] bArr = SEOS_AID;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public static byte[] getSeosFileSystemAppletAid() {
        byte[] bArr = FILE_SYSTEM_AID;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public static byte[] getSeosRootOid() {
        byte[] bArr = MOBILE_KEYS_OID_ROOT;
        return Arrays.copyOf(bArr, bArr.length);
    }
}
