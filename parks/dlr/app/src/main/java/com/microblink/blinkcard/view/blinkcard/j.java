package com.microblink.blinkcard.view.blinkcard;

import android.text.Editable;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardUtils;
import dg0.n;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class j implements a {
    public a.InterfaceC0076a a;
    public boolean b = false;
    public boolean c = false;
    public n d = new n(new Integer[0]);

    @Override // com.microblink.blinkcard.view.blinkcard.a
    public final String a(String str) {
        com.microblink.blinkcard.entities.recognizers.blinkcard.c cVarA = BlinkCardUtils.a(str.replaceAll(" ", ""));
        HashMap map = n.b;
        n nVar = map.containsKey(cVarA) ? (n) map.get(cVarA) : (n) map.get(com.microblink.blinkcard.entities.recognizers.blinkcard.c.Other);
        if (this.d != nVar) {
            this.d = nVar;
        }
        n nVar2 = this.d;
        nVar2.getClass();
        String strReplaceAll = str.replaceAll(" ", "");
        int length = strReplaceAll.length();
        StringBuilder sb = new StringBuilder();
        Iterator it = nVar2.a.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue() - i2;
            if (i >= length) {
                break;
            }
            if (iIntValue > length) {
                sb.append(strReplaceAll.substring(i, length));
                break;
            }
            sb.append(strReplaceAll.substring(i, iIntValue));
            sb.append(" ");
            i2++;
            i = iIntValue;
        }
        return sb.toString().trim();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (this.c) {
            this.c = false;
            return;
        }
        com.microblink.blinkcard.entities.recognizers.blinkcard.c cVarA = BlinkCardUtils.a(editable.toString().replaceAll(" ", ""));
        HashMap map = n.b;
        n nVar = map.containsKey(cVarA) ? (n) map.get(cVarA) : (n) map.get(com.microblink.blinkcard.entities.recognizers.blinkcard.c.Other);
        if (this.d != nVar) {
            this.d = nVar;
            this.c = true;
            String strA = a(editable.toString());
            editable.clear();
            editable.append((CharSequence) strA);
            return;
        }
        int length = editable.length();
        if (length > 0) {
            int i = length - 1;
            char cCharAt = editable.charAt(i);
            boolean zIsDigit = Character.isDigit(cCharAt);
            if (this.d.a.contains(Integer.valueOf(i))) {
                if (this.b) {
                    editable.delete(i, length);
                } else if (cCharAt != ' ') {
                    editable.delete(i, length);
                    if (zIsDigit) {
                        editable.append(" ");
                        editable.append(cCharAt);
                    }
                }
            } else if (this.d.a.contains(Integer.valueOf(length))) {
                if (!this.b) {
                    editable.append(" ");
                }
            } else if (!zIsDigit) {
                editable.delete(i, length);
            }
        }
        gg0.b bVarValidate = validate(editable.toString());
        if (bVarValidate == gg0.b.VALID) {
            this.a.a(bVarValidate);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.b = i3 == 0;
    }

    @Override // com.microblink.blinkcard.view.blinkcard.a
    public final void d(a.InterfaceC0076a interfaceC0076a) {
        this.a = interfaceC0076a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.microblink.blinkcard.view.blinkcard.a
    public final gg0.b validate(String str) {
        return BlinkCardUtils.b(str) ? gg0.b.VALID : gg0.b.INVALID_CARD_NUMBER;
    }
}
