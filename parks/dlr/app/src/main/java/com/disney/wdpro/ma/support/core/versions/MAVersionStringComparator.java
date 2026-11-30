package com.disney.wdpro.ma.support.core.versions;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \n2\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003:\u0001\nB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/core/versions/MAVersionStringComparator;", "Ljava/util/Comparator;", OppStringUtils.EMPTY_STRING, "Lkotlin/Comparator;", "<init>", "()V", "compare", OppStringUtils.EMPTY_STRING, "o1", "o2", "Companion", "ma-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAVersionStringComparator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAVersionStringComparator.kt\ncom/disney/wdpro/ma/support/core/versions/MAVersionStringComparator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n739#2,9:64\n739#2,9:73\n1#3:82\n*S KotlinDebug\n*F\n+ 1 MAVersionStringComparator.kt\ncom/disney/wdpro/ma/support/core/versions/MAVersionStringComparator\n*L\n30#1:64,9\n31#1:73,9\n*E\n"})
public final class MAVersionStringComparator implements Comparator<String> {

    @NotNull
    private static final String REGEX_DOT = "\\.";

    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    @Override // java.util.Comparator
    public int compare(@Nullable String o1, @Nullable String o2) throws NumberFormatException {
        List listEmptyList;
        List listEmptyList2;
        List listSplit;
        List listSplit2;
        Regex regex = new Regex(REGEX_DOT);
        if (o1 == null || (listSplit2 = regex.split(o1, 0)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            if (!listSplit2.isEmpty()) {
                ListIterator listIterator = listSplit2.listIterator(listSplit2.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        listEmptyList = CollectionsKt.emptyList();
                        break;
                    }
                    if (((String) listIterator.previous()).length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit2, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
        }
        if (o2 == null || (listSplit = regex.split(o2, 0)) == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        } else {
            if (!listSplit.isEmpty()) {
                ListIterator listIterator2 = listSplit.listIterator(listSplit.size());
                while (true) {
                    if (!listIterator2.hasPrevious()) {
                        listEmptyList2 = CollectionsKt.emptyList();
                        break;
                    }
                    if (((String) listIterator2.previous()).length() != 0) {
                        listEmptyList2 = CollectionsKt.take(listSplit, listIterator2.nextIndex() + 1);
                        break;
                    }
                }
            } else {
                listEmptyList2 = CollectionsKt.emptyList();
                break;
            }
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
        }
        Iterator it = listEmptyList.iterator();
        Iterator it2 = listEmptyList2.iterator();
        while (true) {
            if (!it.hasNext() && !it2.hasNext()) {
                return 0;
            }
            if (it.hasNext() && it2.hasNext()) {
                Integer numValueOf = Integer.valueOf(Intrinsics.compare(Integer.parseInt((String) it.next()), Integer.parseInt((String) it2.next())));
                if (numValueOf.intValue() == 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
            } else if (it.hasNext()) {
                if (Integer.parseInt((String) it.next()) != 0) {
                    return 1;
                }
            } else if (it2.hasNext() && Integer.parseInt((String) it2.next()) != 0) {
                return -1;
            }
        }
    }
}
