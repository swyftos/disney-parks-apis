package com.disney.wdpro.support.input.validation;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class f extends a {
    @Override // com.disney.wdpro.support.input.validation.e
    public boolean validate(String str) {
        for (char c : str.toCharArray()) {
            if (!Character.isLetter(c) && c != ' ' && c != '-') {
                return false;
            }
        }
        return true;
    }
}
