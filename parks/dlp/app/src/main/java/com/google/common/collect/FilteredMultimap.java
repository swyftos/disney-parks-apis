package com.google.common.collect;

import com.google.common.base.Predicate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
interface FilteredMultimap extends Multimap {
    Predicate entryPredicate();

    Multimap unfiltered();
}
