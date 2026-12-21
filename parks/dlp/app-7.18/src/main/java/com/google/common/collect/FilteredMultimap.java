package com.google.common.collect;

import com.google.common.base.Predicate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
interface FilteredMultimap extends Multimap {
    Predicate entryPredicate();

    Multimap unfiltered();
}
