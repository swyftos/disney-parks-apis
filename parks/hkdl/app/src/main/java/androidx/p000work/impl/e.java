package androidx.p000work.impl;

import b9.b;
import k9.c;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class e extends b {
    public e() {
        super(17, 18);
    }

    @Override // b9.b
    public void migrate(c cVar) {
        cVar.G0("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807");
        cVar.G0("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0");
    }
}
