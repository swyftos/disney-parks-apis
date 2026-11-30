package androidx.p000work.impl;

import b9.b;
import k9.c;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class i extends b {
    public i() {
        super(22, 23);
    }

    @Override // b9.b
    public void migrate(c cVar) {
        cVar.G0("ALTER TABLE `WorkSpec` ADD COLUMN `trace_tag` TEXT DEFAULT NULL");
    }
}
