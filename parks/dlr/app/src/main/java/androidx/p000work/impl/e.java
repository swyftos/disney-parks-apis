package androidx.p000work.impl;

import i9.b;
import r9.c;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class e extends b {
    public e() {
        super(17, 18);
    }

    @Override // i9.b
    public void migrate(c cVar) {
        cVar.G0("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807");
        cVar.G0("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0");
    }
}
