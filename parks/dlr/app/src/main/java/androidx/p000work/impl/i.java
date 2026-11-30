package androidx.p000work.impl;

import i9.b;
import r9.c;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class i extends b {
    public i() {
        super(22, 23);
    }

    @Override // i9.b
    public void migrate(c cVar) {
        cVar.G0("ALTER TABLE `WorkSpec` ADD COLUMN `trace_tag` TEXT DEFAULT NULL");
    }
}
