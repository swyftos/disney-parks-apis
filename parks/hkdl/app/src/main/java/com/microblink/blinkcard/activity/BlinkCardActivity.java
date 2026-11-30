package com.microblink.blinkcard.activity;

import android.content.Intent;
import com.microblink.blinkcard.activity.edit.BlinkCardEditActivity;
import sf0.h;
import tf0.o;
import yg0.b;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class BlinkCardActivity extends a {
    private Intent f;

    @Override // com.microblink.blinkcard.activity.a
    protected final void P1(Intent intent) {
        Intent intent2 = this.f;
        if (intent2 != null) {
            intent.putExtras(intent2);
        }
        ((b) this.b).t().i(intent);
        ((o) this.c).J().i(intent);
    }

    @Override // com.microblink.blinkcard.activity.a
    protected final b S1(Intent intent) {
        return new b(intent);
    }

    @Override // com.microblink.blinkcard.activity.a, rf0.b.d
    public /* bridge */ /* synthetic */ h U0() {
        return super.U0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.microblink.blinkcard.activity.a
    protected final void W1(tg0.b bVar) {
        if (!((b) this.b).v()) {
            super.W1(bVar);
            return;
        }
        Intent intentP1 = BlinkCardEditActivity.P1(this, ((b) this.b).q(), ((b) this.b).r(this), ((b) this.b).s(), ((b) this.b).h(), ((b) this.b).f());
        P1(intentP1);
        startActivityForResult(intentP1, 235);
    }

    protected final void onActivityResult(int i, int i2, Intent intent) {
        if (i == 235) {
            if (i2 == 99) {
                ((o) this.c).p();
            } else {
                this.f = intent;
                super.W1(tg0.b.SUCCESSFUL);
            }
        }
        super/*androidx.fragment.app.r*/.onActivityResult(i, i2, intent);
    }

    @Override // com.microblink.blinkcard.activity.a
    public /* bridge */ /* synthetic */ void onBackPressed() {
        super.onBackPressed();
    }
}
