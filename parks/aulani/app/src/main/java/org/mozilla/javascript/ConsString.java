package org.mozilla.javascript;

import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class ConsString implements CharSequence, Serializable {
    private static final long serialVersionUID = -8432806714471372570L;
    private int depth;
    private final int length;
    private CharSequence s1;
    private CharSequence s2;

    public ConsString(CharSequence charSequence, CharSequence charSequence2) {
        this.s1 = charSequence;
        this.s2 = charSequence2;
        this.length = charSequence.length() + charSequence2.length();
        this.depth = 1;
        if (charSequence instanceof ConsString) {
            this.depth = 1 + ((ConsString) charSequence).depth;
        }
        if (charSequence2 instanceof ConsString) {
            this.depth += ((ConsString) charSequence2).depth;
        }
        if (this.depth > 2000) {
            flatten();
        }
    }

    private Object writeReplace() {
        return toString();
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.depth == 0 ? (String) this.s1 : flatten();
    }

    private synchronized String flatten() {
        if (this.depth > 0) {
            StringBuilder sb = new StringBuilder(this.length);
            appendTo(sb);
            this.s1 = sb.toString();
            this.s2 = "";
            this.depth = 0;
        }
        return (String) this.s1;
    }

    private synchronized void appendTo(StringBuilder sb) {
        appendFragment(this.s1, sb);
        appendFragment(this.s2, sb);
    }

    private static void appendFragment(CharSequence charSequence, StringBuilder sb) {
        if (charSequence instanceof ConsString) {
            ((ConsString) charSequence).appendTo(sb);
        } else {
            sb.append(charSequence);
        }
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.length;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return (this.depth == 0 ? (String) this.s1 : flatten()).charAt(i);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return (this.depth == 0 ? (String) this.s1 : flatten()).substring(i, i2);
    }
}
