package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class AccessRule {
    private final List<? extends Permission> permissions;
    private final SeosTag tag;

    private static class PermissionComparator implements Comparator<Permission> {
        private PermissionComparator() {
        }

        @Override // java.util.Comparator
        public int compare(Permission permission, Permission permission2) {
            return Integer.valueOf(permission.dataReferenceQualifier() & 255).compareTo(Integer.valueOf(permission2.dataReferenceQualifier() & 255));
        }
    }

    AccessRule(SeosTag seosTag, List<? extends Permission> list) {
        DataValidator.notNull(seosTag, "seosTag");
        DataValidator.notNull(list, "permissions");
        this.tag = seosTag;
        this.permissions = list;
        Collections.sort(list, new PermissionComparator());
    }

    byte[] encode() {
        if (this.permissions.isEmpty()) {
            return new byte[0];
        }
        FluentOutputStream fluentOutputStreamWriteLength = new FluentOutputStream().write(this.tag.tagDataClearedConstructed()).writeLength((byte) this.permissions.size());
        Iterator<? extends Permission> it = this.permissions.iterator();
        while (it.hasNext()) {
            fluentOutputStreamWriteLength.write(it.next().dataReferenceQualifier());
        }
        return fluentOutputStreamWriteLength.toByteArray();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && AccessRule.class == obj.getClass() && this.tag.tagClearConstructed() == ((AccessRule) obj).tag.tagClearConstructed();
    }

    List<? extends Permission> getPermissions() {
        return this.permissions;
    }

    SeosTag getTag() {
        return this.tag;
    }

    public int hashCode() {
        return this.tag.hashCode();
    }
}
