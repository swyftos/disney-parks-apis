package org.bouncycastle.math.field;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public interface ExtensionField extends FiniteField {
    int getDegree();

    FiniteField getSubfield();
}
