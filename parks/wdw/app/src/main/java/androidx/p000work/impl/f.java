package androidx.p000work.impl;

import i9.b;
import r9.c;

/* JADX INFO: loaded from: classes13.dex */
final class f extends b {
    public f() {
        super(18, 19);
    }

    @Override // i9.b
    public void migrate(c cVar) {
        cVar.F0("ALTER TABLE `WorkSpec` ADD COLUMN `stop_reason` INTEGER NOT NULL DEFAULT -256");
    }
}
