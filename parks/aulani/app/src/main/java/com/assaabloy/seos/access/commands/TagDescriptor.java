package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class TagDescriptor {
    private static final byte EXTENDED_HEADER_LIST_OBJECT = 77;
    private static final byte TAGLIST_OBJECT = 92;
    private final byte[] getCommandData;
    private final SeosTag tag;

    private TagDescriptor(SeosTag seosTag, byte[] bArr) {
        this.tag = seosTag;
        this.getCommandData = ArrayUtils.copy(bArr);
    }

    static TagDescriptor extendedHeaderList(SeosTag seosTag, byte[] bArr) {
        byte[] byteArray = new FluentOutputStream().write(seosTag.toBytes()).writeLength(bArr.length).write(bArr).toByteArray();
        return new TagDescriptor(seosTag, new FluentOutputStream().write(EXTENDED_HEADER_LIST_OBJECT).writeLength(byteArray.length).write(byteArray).toByteArray());
    }

    static TagDescriptor taglistObject(SeosTag seosTag) {
        return new TagDescriptor(seosTag, new FluentOutputStream().write(TAGLIST_OBJECT).writeLength(seosTag.toBytes().length).write(seosTag.toBytes()).toByteArray());
    }

    byte[] asBytes() {
        return ArrayUtils.copy(this.getCommandData);
    }

    SeosTag tag() {
        return this.tag;
    }
}
