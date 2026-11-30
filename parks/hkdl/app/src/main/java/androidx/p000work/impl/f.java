package androidx.p000work.impl;

import b9.b;
import k9.c;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class f extends b {
    public f() {
        super(18, 19);
    }

    @Override // b9.b
    public void migrate(c cVar) {
        cVar.G0("ALTER TABLE `WorkSpec` ADD COLUMN `stop_reason` INTEGER NOT NULL DEFAULT -256");
    }
}
