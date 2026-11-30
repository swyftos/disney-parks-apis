"""Extract raw resources from every APK in an XAPK, preserving split boundaries."""

from __future__ import annotations

import argparse
from pathlib import Path
from zipfile import ZipFile


def export(xapk_path: Path, destination: Path) -> tuple[int, int]:
    files = 0
    splits = 0
    with ZipFile(xapk_path) as xapk:
        for apk_name in xapk.namelist():
            if not apk_name.endswith(".apk"):
                outer = Path(apk_name)
                if (
                    not apk_name.endswith("/")
                    and not outer.is_absolute()
                    and ".." not in outer.parts
                ):
                    target = destination / "xapk" / outer
                    target.parent.mkdir(parents=True, exist_ok=True)
                    target.write_bytes(xapk.read(apk_name))
                    files += 1
                continue
            splits += 1
            with xapk.open(apk_name) as apk_stream, ZipFile(apk_stream) as apk:
                for entry in apk.infolist():
                    relative = Path(entry.filename)
                    if (
                        entry.is_dir()
                        or relative.is_absolute()
                        or ".." in relative.parts
                        or relative.suffix == ".dex"
                    ):
                        continue
                    target = destination / Path(apk_name).stem / relative
                    target.parent.mkdir(parents=True, exist_ok=True)
                    target.write_bytes(apk.read(entry))
                    files += 1
    return splits, files


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("xapk", type=Path)
    parser.add_argument("destination", type=Path)
    args = parser.parse_args()
    split_count, file_count = export(args.xapk, args.destination)
    print(f"{split_count} APKs, {file_count} resource files")
