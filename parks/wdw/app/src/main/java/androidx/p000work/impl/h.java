package androidx.p000work.impl;

import i9.b;
import r9.c;

/* JADX INFO: loaded from: classes13.dex */
final class h extends b {
    public h() {
        super(20, 21);
    }

    @Override // i9.b
    public void migrate(c cVar) {
        cVar.F0("ALTER TABLE `WorkSpec` ADD COLUMN `required_network_request` BLOB NOT NULL DEFAULT x''");
    }
}
