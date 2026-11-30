package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: classes6.dex */
public abstract class wwwwjj {

    /* JADX INFO: renamed from: bз04370437ззззз, reason: contains not printable characters */
    public static final wwwwjj f1498b04370437 = new jwjjwj();

    /* JADX INFO: renamed from: b043704370437ззззз, reason: contains not printable characters */
    public static final wwwwjj f1497b043704370437 = new jjjjwj();

    /* JADX INFO: renamed from: bззз0437зззз, reason: contains not printable characters */
    public static final wwwwjj f1499b0437 = new wwjjwj();

    /* JADX INFO: renamed from: bзз0437зз0437зз, reason: contains not printable characters */
    public static wwwwjj m6271b04370437(int i) {
        if (i == 0) {
            return f1497b043704370437;
        }
        if ((63488 & i) != 0) {
            return f1499b0437;
        }
        return (i & 1920) != 0 ? f1497b043704370437 : f1498b04370437;
    }

    /* JADX INFO: renamed from: b04370437ззз0437зз */
    public abstract int mo6256b043704370437(int i);

    /* JADX INFO: renamed from: b0437з0437зз0437зз */
    public abstract int mo6257b043704370437();

    /* JADX INFO: renamed from: bз04370437зз0437зз */
    public abstract boolean mo6258b043704370437(int i);

    /* JADX INFO: renamed from: bз0437ззз0437зз */
    public abstract int mo6259b04370437(int i);
}
