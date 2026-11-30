package androidx.p000work.impl;

import b9.b;
import k9.c;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class h extends b {
    public h() {
        super(20, 21);
    }

    @Override // b9.b
    public void migrate(c cVar) {
        cVar.G0("ALTER TABLE `WorkSpec` ADD COLUMN `required_network_request` BLOB NOT NULL DEFAULT x''");
    }
}
