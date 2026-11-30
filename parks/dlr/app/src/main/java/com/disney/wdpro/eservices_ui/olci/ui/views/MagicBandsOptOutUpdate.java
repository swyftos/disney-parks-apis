package com.disney.wdpro.eservices_ui.olci.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import com.disney.wdpro.eservices_ui.olci.databinding.MagicBandsOptOutUpdateBinding;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class MagicBandsOptOutUpdate extends LinearLayout {
    private final MagicBandsOptOutUpdateBinding binding;
    private Listener listener;

    public interface Listener {
        void onCheckedChanged(boolean z);
    }

    public MagicBandsOptOutUpdate(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        MagicBandsOptOutUpdateBinding magicBandsOptOutUpdateBindingInflate = MagicBandsOptOutUpdateBinding.inflate(LayoutInflater.from(context), this, true);
        this.binding = magicBandsOptOutUpdateBindingInflate;
        magicBandsOptOutUpdateBindingInflate.requiredMagicBandsOptOutCheckbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.views.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.lambda$new$0(compoundButton, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(CompoundButton compoundButton, boolean z) {
        Listener listener = this.listener;
        if (listener != null) {
            listener.onCheckedChanged(z);
        }
    }

    public void setChecked(boolean z) {
        this.binding.requiredMagicBandsOptOutCheckbox.setCheckedWithOutTalk(z);
    }

    public void setContent(String str, String str2) {
        this.binding.requiredMagicBandsOptOutTitle.setText(str);
        this.binding.requiredMagicBandsOptOutCheckbox.setText(str2);
    }

    public void setOnCheckedChangeListener(Listener listener) {
        this.listener = listener;
    }
}
