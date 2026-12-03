package com.google.android.flexbox;

import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: FlexContainer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
interface a {
    void b(View view, int i5, int i6, c cVar);

    int c(int i5, int i6, int i7);

    View e(int i5);

    int f(int i5, int i6, int i7);

    int g(View view);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<c> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    void h(c cVar);

    View i(int i5);

    void j(int i5, View view);

    int k(View view, int i5, int i6);

    boolean l();

    void setFlexLines(List<c> list);
}
