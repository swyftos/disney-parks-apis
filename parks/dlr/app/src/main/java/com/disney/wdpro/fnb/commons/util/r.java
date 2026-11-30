package com.disney.wdpro.fnb.commons.util;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/fragment/app/FragmentManager;", "Landroidx/fragment/app/Fragment;", "a", "(Landroidx/fragment/app/FragmentManager;)Landroidx/fragment/app/Fragment;", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFragmentExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentExt.kt\ncom/disney/wdpro/fnb/commons/util/FragmentExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,14:1\n295#2,2:15\n*S KotlinDebug\n*F\n+ 1 FragmentExt.kt\ncom/disney/wdpro/fnb/commons/util/FragmentExtKt\n*L\n11#1:15,2\n*E\n"})
public final class r {
    @Nullable
    public static final Fragment a(@Nullable FragmentManager fragmentManager) {
        List listE0;
        Object obj = null;
        if (fragmentManager == null || (listE0 = fragmentManager.E0()) == null) {
            return null;
        }
        for (Object obj2 : listE0) {
            if (((Fragment) obj2).isVisible()) {
                obj = obj2;
                break;
            }
        }
        return (Fragment) obj;
    }
}
