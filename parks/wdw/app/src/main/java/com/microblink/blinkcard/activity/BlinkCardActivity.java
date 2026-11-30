package com.microblink.blinkcard.activity;

import android.content.Intent;
import com.microblink.blinkcard.activity.edit.BlinkCardEditActivity;
import gg0.h;
import hg0.o;
import mh0.b;

/* JADX INFO: loaded from: classes3.dex */
public final class BlinkCardActivity extends a {
    private Intent f;

    @Override // com.microblink.blinkcard.activity.a
    protected final void f1(Intent intent) {
        Intent intent2 = this.f;
        if (intent2 != null) {
            intent.putExtras(intent2);
        }
        ((b) this.b).t().h(intent);
        ((o) this.c).J().h(intent);
    }

    @Override // com.microblink.blinkcard.activity.a
    protected final b g1(Intent intent) {
        return new b(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.microblink.blinkcard.activity.a
    protected final void j1(hh0.b bVar) {
        if (!((b) this.b).v()) {
            super.j1(bVar);
            return;
        }
        Intent intentF1 = BlinkCardEditActivity.f1(this, ((b) this.b).q(), ((b) this.b).r(this), ((b) this.b).s(), ((b) this.b).h(), ((b) this.b).f());
        f1(intentF1);
        startActivityForResult(intentF1, 235);
    }

    protected final void onActivityResult(int i, int i2, Intent intent) {
        if (i == 235) {
            if (i2 == 99) {
                ((o) this.c).p();
            } else {
                this.f = intent;
                super.j1(hh0.b.SUCCESSFUL);
            }
        }
        super/*androidx.fragment.app.r*/.onActivityResult(i, i2, intent);
    }

    @Override // com.microblink.blinkcard.activity.a
    public /* bridge */ /* synthetic */ void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.microblink.blinkcard.activity.a, fg0.b.d
    public /* bridge */ /* synthetic */ h s0() {
        return super.s0();
    }
}
