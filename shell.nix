let
  nixpkgs = fetchTarball "https://github.com/NixOS/nixpkgs/archive/a4c9b75e9c745f6ed5d7a0b50465571a79a20606.tar.gz";
  pkgs = import nixpkgs { config = { }; overlays = [ ]; };
in

pkgs.mkShellNoCC {
  packages = with pkgs; [
    jdk25
    maven
    nodejs_24
  ];
}
