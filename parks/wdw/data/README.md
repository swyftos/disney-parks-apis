# WDW — extracted data (Couchbase catalog)

Data **extracted at runtime** from the local Couchbase Lite database of the
`com.disney.wdw.android` app **8.27.1 (82705)**, public channel `park-platform-pub`
(see [`../docs/03`](../docs/03-data-replication-couchbase.md) and
[`../docs/06`](../docs/06-data-model.md)).

## Files

| File | Content |
| --- | --- |
| `wdw_finder.jsonl.gz` | **Full dataset**: 7662 decoded documents (Fleece → JSON), one per line `{id, type, doc}`. 48 MB uncompressed. |
| `wdw_dashboard.jsonl.gz` | `dashboard` database (20 docs). |
| `wdw_finder.sample.jsonl` | Readable sample: up to 3 live docs per type (uncompressed). |
| `types_summary.json` | Volume per type, per live type (tombstones excluded) and `entityType` taxonomy. |

Public channel only. The guest's private databases (`finder-private`) are
SQLCipher-encrypted and not included.

## Reading the dataset

```bash
# everything
gunzip -c wdw_finder.jsonl.gz | less
# all attractions, name + id
gunzip -c wdw_finder.jsonl.gz | python -c "import sys,json;[print(json.loads(l)['doc'].get('name'), json.loads(l)['id']) for l in sys.stdin if json.loads(l)['type']=='facilities' and 'Attraction' in l]"
```

## Regenerate / update

The data regenerates (or stays up to date) with the toolkit in
[`../tools/re`](../tools/re):

```bash
# A. from a *.cblite2 database dumped from the app (forensic)
py -3 -I ../tools/re/cb_export.py finder.82705.en_us.cblite2/db.sqlite3 wdw_finder.jsonl

# B. or continuously via a Couchbase Lite 3.x client pointed at
#    wss://realtime-sync-gw.wdprapps.disney.com/park-platform-pub/_blipsync  (see docs/03)
```

Full acquisition method (instrumentation, dump, Fleece decoding):
[`../docs/07`](../docs/07-methodology.md).
