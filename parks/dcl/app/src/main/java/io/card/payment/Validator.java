package io.card.payment;

import android.text.InputFilter;
import android.text.TextWatcher;

/* JADX INFO: loaded from: classes3.dex */
interface Validator extends InputFilter, TextWatcher {
    String getValue();

    boolean hasFullLength();

    boolean isValid();
}
