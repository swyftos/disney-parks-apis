package org.bouncycastle.math.field;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface ExtensionField extends FiniteField {
    int getDegree();

    FiniteField getSubfield();
}
