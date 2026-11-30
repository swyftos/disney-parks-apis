package com.disney.wdpro.eservices_ui.olci.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import bs.d;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class MagicBandsOptOutUpdate extends LinearLayout {
    private final d binding;

    public interface a {
    }

    public MagicBandsOptOutUpdate(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        d dVarC = d.c(LayoutInflater.from(context), this, true);
        this.binding = dVarC;
        dVarC.requiredMagicBandsOptOutCheckbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ds.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.b(compoundButton, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(CompoundButton compoundButton, boolean z) {
    }

    public void setChecked(boolean z) {
        this.binding.requiredMagicBandsOptOutCheckbox.setCheckedWithOutTalk(z);
    }

    public void setOnCheckedChangeListener(a aVar) {
    }
}
