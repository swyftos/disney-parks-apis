package com.disney.wdpro.support.accessibility;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import com.disney.wdpro.support.R$id;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class ConfirmPanelAccessibilityDelegate extends AccessibilityDelegateCompat {
    private ConfirmPanelAccessibilityActions actions;
    private View title;
    private boolean wasTitleButtonFocused;
    private boolean wasYesButtonFocused;
    private View yesButton;

    public ConfirmPanelAccessibilityDelegate(ConfirmPanelAccessibilityActions actions) {
        this.actions = actions;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
        int id = host.getId();
        if (event.getEventType() == 32768) {
            if (this.wasYesButtonFocused) {
                if (id == R$id.img_pulldown_button) {
                    this.actions.focusView(this.yesButton);
                    return;
                }
            } else if (this.wasTitleButtonFocused && (id == R$id.confirm_panel_title || id == R$id.panel_go_back_touch)) {
                this.actions.focusView(this.title);
                return;
            }
        } else if (event.getEventType() == 65536) {
            if (id == R$id.confirm_panel_yes) {
                this.wasYesButtonFocused = true;
                this.yesButton = host;
            } else if (id == R$id.confirm_panel_title) {
                this.wasTitleButtonFocused = true;
                this.title = host;
            } else {
                this.wasYesButtonFocused = false;
                this.wasTitleButtonFocused = false;
            }
        }
        super.onInitializeAccessibilityEvent(host, event);
    }
}
