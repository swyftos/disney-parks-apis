package com.disney.wdpro.support.accessibility;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class ConfirmPanelAccessibilityDelegate extends AccessibilityDelegateCompat {
    private ConfirmPanelAccessibilityActions actions;
    private View title;
    private boolean wasTitleButtonFocused;
    private boolean wasYesButtonFocused;
    private View yesButton;

    public ConfirmPanelAccessibilityDelegate(ConfirmPanelAccessibilityActions confirmPanelAccessibilityActions) {
        this.actions = confirmPanelAccessibilityActions;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        int id = view.getId();
        if (accessibilityEvent.getEventType() == 32768) {
            if (this.wasYesButtonFocused) {
                if (id == R.id.img_pulldown_button) {
                    this.actions.focusView(this.yesButton);
                    return;
                }
            } else if (this.wasTitleButtonFocused && (id == R.id.confirm_panel_title || id == R.id.panel_go_back_touch)) {
                this.actions.focusView(this.title);
                return;
            }
        } else if (accessibilityEvent.getEventType() == 65536) {
            if (id == R.id.confirm_panel_yes) {
                this.wasYesButtonFocused = true;
                this.yesButton = view;
            } else if (id == R.id.confirm_panel_title) {
                this.wasTitleButtonFocused = true;
                this.title = view;
            } else {
                this.wasYesButtonFocused = false;
                this.wasTitleButtonFocused = false;
            }
        }
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }
}
