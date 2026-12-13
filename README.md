<p align="center"><a href="README.en.md">English version</a></p>

<div align="center">

# 🤖 Robocode Championship Manager

**Organize campeonatos de [Robocode](https://robocode.sourceforge.io/) com cara de fliperama:
inscrições pela web, chaveamento automático, batalhas em 3D e cerimônia de pódio.**

![Java 21](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![JavaFX 21](https://img.shields.io/badge/JavaFX-21-blue)
![Maven](https://img.shields.io/badge/build-Maven-C71A36?logo=apachemaven)
![Licença GPLv3](https://img.shields.io/badge/licen%C3%A7a-GPLv3-green)

![Tela inicial](docs/images/start.jpg)

</div>

---

## Sumário

- [O que ele faz](#-o-que-ele-faz)
- [A história](#-a-história)
- [As arenas](#-as-arenas)
- [Personagens](#-personagens)
- [Instalação](#-instalação)
  1. [Instale o Robocode](#1-instale-o-robocode)
  2. [Baixe o programa](#2-baixe-o-programa)
  3. [Instale o programa](#3-instale-o-programa)
  4. [Primeira abertura](#4-primeira-abertura)
- [Tutorial: organizando um campeonato](#-tutorial-organizando-um-campeonato)
  1. [Configure](#1-configure)
  2. [Abra as inscrições](#2-abra-as-inscrições)
  3. [Sorteie o chaveamento](#3-sorteie-o-chaveamento)
  4. [Rode as batalhas](#4-rode-as-batalhas)
  5. [A cerimônia do pódio](#5-a-cerimônia-do-pódio)
- [Tutorial: inscrevendo o robô da sua equipe](#-tutorial-inscrevendo-o-robô-da-sua-equipe)
- [Todos os controles](#-todos-os-controles)
- [Regras do campeonato](#-regras-do-campeonato)
- [Para desenvolvedores](#-para-desenvolvedores)
- [Licença](#-licença)

---

## ✨ O que ele faz

| | |
|---|---|
| 🌐 **Inscrições pela web** | As equipes cadastram robô, código fonte, logotipo, lema e música tema num site servido pelo próprio programa. |
| 🗂️ **Equipes e robôs** | Uma tela do organizador (`Ctrl + E`) lista os robôs, mostra tudo o que cada equipe enviou (com o tanque em 3D girando) e deixa editar qualquer informação, trocar arquivos, adicionar e excluir robôs. |
| 🏆 **Chaveamento automático** | Eliminatória simples ou dupla (com repescagem), com qualquer número de robôs, e uma única grande final. |
| 🎮 **Batalhas em 3D** | O Robocode roda escondido; a batalha é gravada e reproduzida em 3D com HUD de jogo de luta, câmera cinematográfica e replay em câmera lenta do golpe final. |
| 🌋 **Seis arenas** | Cidade neon, forja vulcânica, tundra glacial, floresta tropical, Éden Solar e areias do Oriente Médio, cada uma com seus bichos, que fogem quando a batalha esquenta. |
| 🎵 **Música e som** | Cada equipe entra com sua música; tiros, explosões, esteiras e torres têm som próprio. Cada arena tem a sua trilha, tocada na escala da região que ela representa. |
| 🥇 **Pódio** | No fim, o campeão aparece e o terceiro, o segundo e o primeiro lugares são revelados um a um, com troféus de bronze, prata e ouro. |
| 🗄️ **Relatório, arquivo e backup** | `Ctrl + D` gera o relatório do campeonato (uma página e uma tabela de partidas), arquiva o campeonato e os robôs em um `.zip`, faz backup do banco, restaura um backup ou um arquivo e apaga os dados (sempre depois de um backup automático). Os arquivos vão para `reports`, `archives` e `backups`, ao lado do arquivo do banco. |
| ↩️ **Desfazer** | Errou um resultado? `Ctrl + Z` desfaz o último. |

Tudo roda em tela cheia, com menus e diálogos no estilo de um jogo de fliperama.

---

## 📜 A história

Em 2150, nações africanas, com uma tecnologia sem precedentes, obrigaram as potências militares a abandonar a guerra. Veio a reconstrução do planeta, e com ela uma pergunta: o que fazer com o espírito bélico da humanidade? A resposta foi o **Robocode**, batalhas de robôs de combate dentro de arenas protegidas por campos de força, para competir sem destruir. A administração é africana, os apresentadores são os personagens da transmissão, e cada uma das seis arenas fica numa região do planeta, com a grande final no Éden Solar, na África central.

Leia a história completa em **[docs/HISTORIA.md](docs/HISTORIA.md)**.

---

## 🌍 As arenas

Cada batalha acontece numa arena sorteada (ou numa arena fixa, se você preferir).

<table>
<tr>
<td width="50%"><img src="docs/images/batalha-neon.jpg" alt="Grade Neon"><br><b>Grade Neon</b> (Ásia): uma cidade neon sobre uma grade ciano, com estradas e carros de luz entre os prédios. Depois dos movimentos de unificação dos povos asiáticos, Japão e China se tornaram uma única região, e a arena fica numa metrópole dela. A trilha é um synthwave nas escalas do Extremo Oriente: o hirajoshi japonês sobre os acordes menores e a pentatônica chinesa sobre os maiores, com um koto dedilhando a frase.</td>
<td width="50%"><img src="docs/images/batalha-vulcao.jpg" alt="Forja Vulcânica"><br><b>Forja Vulcânica</b> (Havaí): depois das lutas por independência, o Havaí aproveitou seus recursos termais e vulcânicos para se desenvolver e criou uma tecnologia própria, que extrai energia geotérmica dos vulcões: a forja vulcânica. A arena é um lago de lava com vulcões e ilhas de basalto, sob um céu de cinzas, cercado de penhascos com cavernas onde brilham fungos e voam morcegos. A trilha são tambores de guerra: claves, taikos e uma kalimba na pentatônica menor.</td>
</tr>
<tr>
<td width="50%"><img src="docs/images/arena-gelo-aurora.jpg" alt="Tundra Glacial"><br><b>Tundra Glacial</b> (extremo norte, Rússia): depois da Revolução pela Paz, liderada pelos países africanos, as camadas de gelo polares voltaram a se formar e o ecossistema da região foi restaurado, com a ajuda do povo inuíte. A arena tem cristais de gelo, neve caindo, uma aurora boreal que ondula no céu e um mar glacial com pinguins. A trilha homenageia esse povo e se inspira no canto inuíte, que não tem escala própria, só hábitos: poucas notas numa faixa estreita, sobre um tambor de moldura, com dois cantores de garganta que respondem à respiração um do outro.</td>
<td width="50%"><img src="docs/images/batalha-selva.jpg" alt="Floresta Tropical"><br><b>Floresta Tropical</b> (América Latina): ao conquistar sua independência de fato, a América Latina se uniu num único bloco e restaurou seus biomas, destacando-se como fornecedora de biotecnologia e bioengenharia avançadas. A arena é uma mata fechada cortada por rios, com cachoeiras que despencam de paredões de rocha úmida, cobertos de mata e de cipós. A trilha é latino-americana: em sol maior, com os acordes I, V, vi e IV sobre o tresillo (3 + 3 + 2), o ritmo que atravessa a música do continente. Uma marimba canta a melodia, sobre baixo, violão, bombo, congas, maracas, güiro e as claves do son.</td>
</tr>
<tr>
<td width="50%"><img src="docs/images/batalha-oriente.jpg" alt="Areias do Oriente Médio"><br><b>Areias do Oriente Médio</b>: depois da derrota e da contenção dos países que promoviam a guerra na região, o Oriente Médio voltou aos seus dias de glória, desenvolvendo a medicina, a matemática e outras tecnologias; na paz, floresceram a arte, a arquitetura e a integração com o meio ambiente. A arena é um pátio de azulejos zellij cercado de dunas e oásis, diante de uma cidade futurista de arquitetura islâmica, sob um pôr do sol. A música é na escala árabe (maqam hijaz): alaúde, ney e darbuka.</td>
<td width="50%"><img src="docs/images/batalha-eden.jpg" alt="Éden Solar"><br><b>Éden Solar</b> (África central, perto do atual Congo): depois de liderar a revolução pela paz mundial, a África, riquíssima em minerais e recursos naturais, viveu um grande surto de desenvolvimento local, e por isso sedia a final do campeonato. A arena é um estádio de paredes de musgo aberto a um céu de tempestade, com baobás que brilham, cercado por uma cidade solarpunk africana. A trilha é afrofuturista, na escala heptatônica equidistante dos xilofones de Malawi e Moçambique. Só aparece na grande final; se você fixar outra arena, a final usa a fixada.</td>
</tr>
</table>

Primeiro vem a tela do "VS" (com a fase, os nomes e a arena) e, em seguida, os robôs são apresentados, já enquanto a batalha carrega (o carregamento é só uma linha pequena no canto da tela). Se a batalha demorar mais que a apresentação, a câmera passeia pelo cenário até ela ficar pronta; o que sobrar do passeio vem antes do primeiro round: dá uma volta por cima da arena, fica 2 segundos num dos bichos que vivem nela e depois sobrevoa o campo, até onde a batalha começa. No deserto o passeio começa pela cidade: a câmera olha para cima, para um arranha-céu, e voa baixo por uma avenida até sair sobre as dunas, diante da arena. Na forja vulcânica a câmera se aproxima de uma caverna no pé dos penhascos, onde brilham fungos e voam morcegos.
Eles nunca entram na área de batalha, mas se assustam com os tiros e as explosões.

![Uma salamandra da Forja Vulcânica](docs/images/bicho-vulcao.jpg)

---

## 🎭 Personagens

Durante a batalha, **apresentadores** comentam o que acontece, e **bichos** vivem em cada arena. Nenhum deles interfere no resultado: são o show em volta da luta.

### Apresentadores

Cada tipo de acontecimento tem o seu apresentador. Quando algo importante acontece, ele aparece de baixo da tela para comentar, e sai quando não há mais nada a dizer. Eles dividem a tela por igual: ao longo do campeonato, **todos aparecem o mesmo número de vezes** (a diferença entre eles nunca passa de uma aparição). Quando o apresentador do assunto já apareceu mais do que algum colega, quem fala é um dos que apareceram menos; e o mesmo apresentador não aparece duas vezes seguidas. A contagem fica guardada com o campeonato, de uma batalha para a outra, mesmo que o programa seja fechado. Os grandes momentos (início e fim do round, nocaute, manchetes) sempre são ditos.

<table>
<tr><th></th><th>Apresentador</th><th>Comenta sobre</th><th>Como ele é</th></tr>
<tr>
<td width="300" align="center" valign="top"><img src="docs/images/apresentador-kayode.png" height="240" alt="Kayodê"></td>
<td valign="top"><b>Kayodê</b><br>Comunicador e cientista social</td>
<td valign="top">Início e fim do round, nocaute e as manchetes do final (como <i>VIRADA HISTÓRICA!</i>)</td>
<td valign="top">O mestre de cerimônias: jovem e carismático, de microfone na mão e gravata-borboleta. Formado em comunicações e ciências sociais, conquista a simpatia do público e cria expectativa antes de cada batalha. Estuda psicologia de massas.</td>
</tr>
<tr>
<td width="300" align="center" valign="top"><img src="docs/images/apresentador-bene.png" height="240" alt="Benê"></td>
<td valign="top"><b>Benê</b><br>Professor e matemático</td>
<td valign="top">Números e conquistas: precisão, <i>PERFECT!</i>, vitórias esmagadoras</td>
<td valign="top">O analista veterano: calmo, de headset e tablet na mão. Professor e matemático respeitado, é o mais velho da equipe e fala com dados. Foi sob a sua tutela que os sistemas de medição e estatística foram construídos, e as suas histórias ajudam os mais jovens.</td>
</tr>
<tr>
<td width="300" align="center" valign="top"><img src="docs/images/apresentador-zuri.png" height="240" alt="Zuri"></td>
<td valign="top"><b>Zuri</b><br>Política pública mundial</td>
<td valign="top">Paredes e colisões, como <i>"deu de cara com o campo de força!"</i></td>
<td valign="top">A juíza da luta: de camisa listrada, aponta quando alguém bate na parede e não deixa passar nada. Convidada de honra, é também a principal responsável pela política de paz da Federação Africana; a visão analítica e generalista a faz uma ótima juíza.</td>
</tr>
<tr>
<td width="300" align="center" valign="top"><img src="docs/images/apresentador-dandara.png" height="240" alt="Dandara"></td>
<td valign="top"><b>Dandara</b><br>Mestra em sistemas inteligentes</td>
<td valign="top">Golpes, dano crítico e combos (como <i>"Potência máxima!"</i> e <i>"Sequência implacável!"</i>)</td>
<td valign="top">A lutadora confiante: direta e intensa, comemora cada pancada certeira. Mestra em sistemas computacionais e inteligentes, é tutora das novas equipes e já levou as técnicas de inteligência artificial do Robocode a todos os continentes.</td>
</tr>
<tr>
<td width="300" align="center" valign="top"><img src="docs/images/apresentador-luana.png" height="240" alt="Luana"></td>
<td valign="top"><b>Luana</b><br>Esportista radical</td>
<td valign="top">Tiros longos, tiros que se anulam e erros de mira (como <i>"calibra essa mira!"</i>)</td>
<td valign="top">A esportista radical: descontraída, de jaqueta de foguetes e sinal de paz. Apaixonada por corridas de alta velocidade e acrobacias com asas autoplanáveis, destaca os momentos em que exatidão e precisão contam. Apresenta um programa de esportes radicais toda semana.</td>
</tr>
<tr>
<td width="300" align="center" valign="top"><img src="docs/images/apresentador-caio.png" height="240" alt="Caio"></td>
<td valign="top"><b>Caio</b><br>Artista e diretor da transmissão</td>
<td valign="top">Quem está na frente, reviravoltas e silêncios longos (como <i>"Reviravolta!"</i>)</td>
<td valign="top">O artista da transmissão: tranquilo, de fone e moletom. Formado em música e cinema, cuida da identidade visual, da divulgação e da transmissão para bilhões de espectadores, e prepara um museu com todas as batalhas desde a primeira.</td>
</tr>
<tr>
<td width="300" align="center" valign="top"><img src="docs/images/apresentador-nala.png" height="240" alt="Nala"></td>
<td valign="top"><b>Nala</b><br>Engenheira de robótica</td>
<td valign="top">Fogo, perigo e nocaute duplo (como <i>"Alerta vermelho!"</i>)</td>
<td valign="top">A engenheira atenta: de macacão e chave inglesa, avisa quando um robô está por um fio. Formada em robótica e processos industriais, fiscaliza a construção dos robôs e as lutas, e criou os canhões de energia que equipam as arenas.</td>
</tr>
</table>

A vida de cada um, de Kayodê a Nala, está em [docs/HISTORIA.md](docs/HISTORIA.md#8-os-personagens-do-robocode).

### Bichos das arenas

Cada arena tem os seus bichos. Eles andam pelo cenário, **nunca entram na área da batalha** e fogem quando há tiros ou explosões por perto. Antes da primeira batalha, a câmera dá uma volta por cima da arena, fica 2 segundos num deles e depois segue o seu passeio.

| | | |
|---|---|---|
| <img src="docs/images/bicho-monkey.jpg" width="300" alt="Macaco"><br>**Macaco**<br><i>Floresta Tropical</i><br>Entre as árvores e perto do rio. | <img src="docs/images/bicho-bird.jpg" width="300" alt="Pássaro"><br>**Pássaro**<br><i>Floresta Tropical (um a cada três bichos)</i><br>Voa pela mata e se mistura às folhas. | <img src="docs/images/bicho-penguin.jpg" width="300" alt="Pinguim"><br>**Pinguim**<br><i>Tundra Glacial</i><br>Anda pelo gelo e, na água do mar glacial, nada. |
| <img src="docs/images/bicho-beetle.jpg" width="300" alt="Besouro"><br>**Besouro**<br><i>Grade Neon</i><br>Corre pelas bordas da grade, entre os prédios de neon. | <img src="docs/images/bicho-salamander.jpg" width="300" alt="Salamandra"><br>**Salamandra**<br><i>Forja Vulcânica</i><br>Anda pelas rochas e pela cinza, perto da lava. | <img src="docs/images/bicho-bat.jpg" width="300" alt="Morcego"><br>**Morcego**<br><i>Forja Vulcânica (um a cada três bichos)</i><br>Voa pela arena, acima das rochas. |
| <img src="docs/images/bicho-scorpion.jpg" width="300" alt="Escorpião"><br>**Escorpião**<br><i>Areias do Oriente Médio (dois a cada três bichos)</i><br>Anda pela areia em volta do pátio, com a cauda curvada sobre as costas e o ferrão em cima. | | |

> [!NOTE]
> A coluna "Como ele é" é uma leitura do estilo de cada personagem, feita a partir das falas e da aparência; quem cada um é está nas biografias. Nada disso tem regras de jogo ligadas.

---

## 📥 Instalação

Esta parte é para quem vai **usar** o programa. Não é preciso saber programar.

São três passos: instalar o **Robocode** (é ele que faz as batalhas), instalar o **Campeonato** e, na primeira vez, dizer ao programa onde está o Robocode.

### 1. Instale o Robocode

O programa não traz o Robocode, então instale-o primeiro.

1. **Java.** O Robocode precisa de Java. Se o seu computador ainda não tem, baixe o Java 21 no site [adoptium.net](https://adoptium.net) (escolha a opção **Temurin**) e instale.
2. **Robocode.** Baixe-o no site oficial [robocode.sourceforge.io](https://robocode.sourceforge.io/). O arquivo se chama parecido com `robocode-…-setup.jar`.
3. Dê **dois cliques** no arquivo baixado e siga o instalador.
4. **Anote a pasta** onde o Robocode foi instalado. Dentro dela existe uma pasta chamada `robots`. Você vai precisar dela no passo 4.

### 2. Baixe o programa

Abra a [página de downloads](https://github.com/ensismoebius/robocode-championship-manager/releases/latest) e baixe o arquivo do seu sistema:

| Seu computador | Arquivo para baixar |
|---|---|
| Windows | `RobocodeChampManager-6.0.exe` |
| Mac com chip Apple (M1, M2, M3, M4…) | `RobocodeChampManager-6.dmg` |
| Ubuntu 24.04 | `robocodechampmanager_6_ubuntu24.04_amd64.deb` |
| Debian 13 | `robocodechampmanager_6_debian13_amd64.deb` |
| Fedora | `robocodechampmanager-6-1.x86_64.rpm` |
| Arch Linux | `robocodechampmanager-6-1-x86_64.pkg.tar.zst` |

> [!NOTE]
> Não sabe o seu Mac? Clique na maçã no canto da tela → **Sobre este Mac**. Se aparecer **Chip Apple** seguido de M1, M2, M3 ou M4, use o `.dmg`. Macs com processador **Intel** não são suportados por este instalador.

### 3. Instale o programa

**Windows**

1. Dê **dois cliques** no arquivo `.exe`.
2. Vai aparecer a janela **"O Windows protegeu o seu PC"**, porque o programa ainda não é assinado digitalmente. Clique em **Mais informações** e depois em **Executar assim mesmo**.
3. Siga o instalador (**Avançar**, **Avançar**, **Instalar**, **Concluir**). O programa fica no **Menu Iniciar**.

**macOS**

1. Dê **dois cliques** no arquivo `.dmg` e arraste o ícone do programa para a pasta **Aplicativos**.
2. Abra a pasta **Aplicativos**, clique com o **botão direito** no programa e escolha **Abrir**. Confirme em **Abrir** na janela que aparecer.
3. Se o Mac só mostrar "não pode ser aberto", vá em **Ajustes do Sistema → Privacidade e Segurança**, role até o aviso sobre o programa e clique em **Abrir Mesmo Assim**. (Em versões antigas do macOS, o caminho é **Configurações do Sistema**.)

**Ubuntu e Debian**

- **Jeito fácil:** dê **dois cliques** no arquivo `.deb`. Vai abrir a Central de Programas: clique em **Instalar** e digite a senha do computador.
- **Pelo terminal:** abra o terminal, vá até a pasta onde o arquivo foi baixado e instale:
  ```bash
  cd ~/Downloads
  sudo apt install ./robocodechampmanager_6_ubuntu24.04_amd64.deb
  ```
  (no Debian, use o arquivo `…debian13…`)

**Fedora**

- Dê **dois cliques** no arquivo `.rpm` e clique em **Instalar**, ou, no terminal:
  ```bash
  cd ~/Downloads
  sudo dnf install ./robocodechampmanager-6-1.x86_64.rpm
  ```

**Arch Linux**

- No terminal:
  ```bash
  cd ~/Downloads
  sudo pacman -U ./robocodechampmanager-6-1-x86_64.pkg.tar.zst
  ```

No Linux, o programa é instalado em `/opt/robocodechampmanager`. Se ele não aparecer no menu de aplicativos, abra-o pelo terminal com `/opt/robocodechampmanager/bin/RobocodeChampManager`.

### 4. Primeira abertura

1. Abra o programa. Ele ocupa a tela inteira e não tem botão de fechar: para sair, use **Ctrl + Q**.
2. Na primeira vez aparece a tela **Configurações**, inteira dentro do programa, com uma explicação sob cada campo. Vá na aba **Sistema** e preencha:
   - **Diretório do robocode**: clique em **Escolher...** e selecione a pasta do Robocode do passo 1 (a que contém `robots`). **Este campo é obrigatório.**
3. Na aba **Tela inicial** você pode mudar o título e o subtítulo. As outras abas podem ficar como estão.
4. Clique em **Salvar** (ou **Enter**). **Esc** cancela. Se algo estiver errado, o campo fica em vermelho, a aba certa abre e a mensagem diz o que corrigir.

![As abas da configuração](docs/images/config.jpg)

Depois, para mudar qualquer coisa, aperte **C** a qualquer momento. Em qualquer tela, as dicas de atalhos só aparecem enquanto você segura **Alt**.

### 5. Pronto!

A tela inicial aparece com o título do campeonato. A partir daqui:

- Para organizar um campeonato, siga o [Tutorial: organizando um campeonato](#-tutorial-organizando-um-campeonato).
- Para inscrever um robô, a equipe segue o [Tutorial: inscrevendo o robô da sua equipe](#-tutorial-inscrevendo-o-robô-da-sua-equipe).

### Problemas comuns

| O que acontece | O que fazer |
|---|---|
| O Windows diz que o programa não é seguro | Clique em **Mais informações** → **Executar assim mesmo** (passo 3). |
| O Mac diz que o programa não pode ser aberto | Use **Abrir Mesmo Assim** em **Privacidade e Segurança** (passo 3). |
| A batalha não começa, ou aparece erro sobre o Robocode | Aperte **C**, aba **Sistema**, e confira o **Diretório do robocode**: ele deve ser a pasta que contém `robots`. |
| As equipes não conseguem abrir o endereço de inscrição | O computador do campeonato e os das equipes precisam estar na mesma rede (Wi-Fi ou cabo). Se o Windows perguntar sobre o firewall, permita o acesso em **redes privadas**. A porta é a 8080, que pode ser mudada na aba **Tela inicial**. |
| Quero atualizar o programa | Baixe a versão nova e instale-a. Os seus dados e configurações ficam numa pasta do usuário, não na pasta do programa. |

Os dados ficam em `~/RobocodeChampManager` (a pasta **Usuário** da sua conta). **Apagar essa pasta apaga os campeonatos**, então faça uma cópia antes.

---

## 📖 Tutorial: organizando um campeonato

### 1. Configure

Na primeira vez que o programa abre, ele pede a configuração. Depois, aperte **`C`** a qualquer
momento para mudá-la. A configuração é uma tela do próprio programa, e cada campo tem uma linha
explicando o que ele aceita. As mudanças valem na hora, sem reiniciar: o servidor web muda de
porta e o novo banco de dados é aberto na mesma hora.

![A aba Tela inicial da configuração](docs/images/config.jpg)

<table>
<tr>
<td width="50%"><img src="docs/images/config-batalha.jpg" alt="A aba Batalha"><br><b>Batalha</b>: o tipo (por pontos ou por K.O.), o número de partidas, a exibição e a velocidade.</td>
<td width="50%"><img src="docs/images/config-arena.jpg" alt="A aba Arena e som"><br><b>Arena e som</b>: a arena, a música, o volume e a suavização de bordas.</td>
</tr>
</table>

| Aba | O que tem lá |
|---|---|
| **Tela inicial** | Título e subtítulo da tela inicial (um subtítulo vazio não aparece), se as inscrições estão abertas e a porta do site de inscrições (8080 por padrão). |
| **Batalha** | O tipo de batalha (por pontos ou por K.O.) e o número de partidas, exibição (3D no gerenciador ou a janela clássica do Robocode), velocidade inicial e o texto do início do round (`FIGHT!`). |
| **Arena e som** | Arena e música (sorteadas ou fixas; são sete músicas, e cada arena tem a sua), "usar a mesma música da arena", volume e a suavização de bordas (desligue se a batalha ficar lenta). |
| **Sistema** | O arquivo do banco SQLite e a pasta do Robocode (a que tem a pasta `robots`). |

A configuração fica em `~/robocodeChampManager.config` e os dados em
`~/RobocodeChampManager/robochamp.db` (as tabelas são criadas sozinhas).

### 2. Abra as inscrições

Com as inscrições abertas, a tela inicial mostra o endereço onde as equipes cadastram seus
robôs. Projete essa tela para todo mundo ver! **`Ctrl + S`** abre ou fecha as inscrições.

Não decore os atalhos: **segure `Alt`** e eles aparecem. Isso vale para o programa todo, inclusive durante a batalha: as dicas ficam escondidas, para deixar a tela limpa, e surgem só enquanto a tecla está apertada.

![Segurando Alt na tela inicial](docs/images/keys.jpg)

O passo a passo das equipes está em
[Tutorial: inscrevendo o robô da sua equipe](#-tutorial-inscrevendo-o-robô-da-sua-equipe).

#### Equipes e robôs: ver, editar, adicionar e excluir

![Tela de equipes e robôs](docs/images/robos-editor.jpg)

**`Ctrl + E`** abre a tela das equipes e dos robôs. À esquerda fica a lista de robôs cadastrados;
ao clicar em um, o formulário mostra tudo o que a equipe enviou, e o tanque do robô gira em 3D
ao lado dos arquivos (arraste com o mouse para girá-lo).

- **Tudo pode ser editado**: time, robô, login, senha (em branco, mantém a atual), lema, pessoas
  (nome, RM e e-mail), início da música e código fonte.
- **Os arquivos podem ser trocados**: **Trocar...** sob o logotipo, sob a música (dá para ouvir
  na hora), sob o robô compilado (se o nome for o do empacotador, o time e o robô são preenchidos
  sozinhos) e **Carregar...** no código fonte.
- **+ Novo** adiciona um robô: ele precisa de tudo, inclusive o `.jar`, o logotipo e a música.
- **Excluir** remove o robô. Se ele estiver em campeonatos, a confirmação avisa quantos, porque
  eles são apagados junto, com os resultados.
- **Salvar** confere as mesmas regras da inscrição pela web e diz o que está errado. Se houver
  alterações não salvas, o programa pergunta antes de trocar de robô ou voltar.

### 3. Sorteie o chaveamento

Quando todos tiverem se inscrito, aperte **`Ctrl + G`** para sortear um campeonato com todos os
robôs cadastrados, depois **`R`** para ver o chaveamento.

![O chaveamento](docs/images/bracket.jpg)

- A chave principal fica em cima, a repescagem embaixo, as finais e a classificação ao lado.
- **Todo robô joga em toda rodada.** Quando o número de robôs da rodada é ímpar, o que fica sem par joga um **desafio** (o cartão traz `· desafio` no cabeçalho) contra o perdedor da primeira partida da rodada: quem vence avança, e quem perde vai para a repescagem.
- **Semifinais e finais são avisadas**: na tela da chave a próxima partida aparece em dourado com o nome da fase, e na arena 3D o nome da fase (★ SEMIFINAL ★, ★ FINAL ★) aparece na abertura, no placar durante a batalha e na fala do apresentador.
- Clique numa partida para selecioná-la; depois de cada resultado a próxima é selecionada sozinha.
- **`+`**, **`-`** e **`0`** aproximam, afastam e mostram a chave inteira (ou `Ctrl` + roda do mouse);
  arraste, use a roda ou as setas para mover.

Depois de um resultado o chaveamento mostra o que aconteceu como num jogo: a câmera vai até a
partida, revela vencedor e perdedor, os robôs andam para as próximas partidas e a câmera
aproxima a próxima batalha. Qualquer tecla ou clique pula a animação.

![A chave inteira](docs/images/bracket-wide.jpg)

### 4. Rode as batalhas

**`N`** seleciona a próxima partida e **`B`** mostra a tela de versus:

![Tela de versus](docs/images/versus.jpg)

**`M`** apresenta os robôs da partida, com equipe, lema e quem os desenvolveu:

![Apresentação do robô](docs/images/robot.jpg)

**`S`** começa a batalha. Primeiro vem a tela do "VS", e depois cada robô entra em cena ao som da música da sua equipe...

![Robô apresentado na arena](docs/images/apresentacao-3d.jpg)

...depois (tudo isso enquanto a batalha carrega, com a câmera passeando pelo cenário se ela demorar mais) a câmera passeia pela arena (uma volta por cima, 2 segundos num bicho e o sobrevoo até o campo; no deserto, antes disso, a cidade; na forja vulcânica, uma caverna com seus morcegos) e cada round começa com uma contagem de 3 segundos.

![Os dois robôs frente a frente](docs/images/versus-3d.jpg)

Em **semifinais** e **finais** o programa avisa: o nome da fase aparece em dourado na abertura (★ SEMIFINAL ★, ★ FINAL ★), o placar mostra a fase durante toda a batalha e o apresentador anuncia a partida.

![Aviso de final na arena](docs/images/fase-final.jpg)

Durante a luta, a barra de energia de cada robô fica no alto da tela. Os tanques usam as cores
que o robô escolheu no seu código, e os tiros saem na cor de quem atirou. Quando um robô é
destruído, os momentos antes da sua morte são repetidos em câmera lenta, seguindo o tiro fatal.

![Batalha na Tundra Glacial](docs/images/batalha-gelo.jpg)

| Durante a batalha 3D (segure `Alt` para ver estas dicas na tela) | |
|---|---|
| `V` | Troca a câmera: **CINEMATOGRÁFICA** (segue a ação sozinha), **LIVRE**, **ISOMÉTRICA** e **VISTA DE CIMA** |
| `Espaço` | Pausa |
| `←` `→` (ou `-` `+`) | Mais devagar / mais rápido |
| `Enter` | Pula o que está passando (apresentação, sobrevoo ou replay); senão vai para o resultado |
| `Esc` | O mesmo, e pula a apresentação de todos os robôs |
| Arrastar | Gira a câmera (arrastar na câmera cinematográfica passa para a livre) |
| Roda do mouse | Zoom |

O vencedor é gravado sozinho. Se precisar declarar o resultado na mão, **`1`** e **`2`** dão a
vitória ao primeiro ou ao segundo robô; **`Ctrl + Z`** desfaz o último resultado.

### 5. A cerimônia do pódio

Quando a última batalha termina, a tela escurece, a música sobe e o campeão aparece:

![O campeão](docs/images/campeao.jpg)

Então **`Espaço`**, **`Enter`** ou **`→`** revelam o terceiro, o segundo e o primeiro lugares, um
de cada vez, cada um com seu robô, equipe, lema e troféu.

<table>
<tr>
<td width="50%"><img src="docs/images/podio-terceiro.jpg" alt="Terceiro lugar revelado"></td>
<td width="50%"><img src="docs/images/podio.jpg" alt="O pódio completo"></td>
</tr>
</table>

**`←`** volta um lugar e **`R`** abre o chaveamento. Com o campeonato encerrado, `S`, `1`, `2`, `B`
e `M` abrem o pódio de novo.

---

## 📝 Tutorial: inscrevendo o robô da sua equipe

> Esta parte é para as equipes. O endereço aparece na tela inicial do campeonato, algo como
> `http://192.168.0.10:8080`.

**1. Abra o endereço no navegador.** Se a sua equipe ainda não tem login, clique em
**Cadastre seu time**. Se já tem, entre com o login e a senha para alterar o cadastro.

![Página de entrada](docs/images/web-login.jpg)

**2. Preencha o cadastro.**

<img src="docs/images/web-cadastro.jpg" alt="Formulário de cadastro" width="480" align="right">

- **Dados de login**: um login e uma senha que toda a equipe pode usar.
- **Dados do time**:
  - o **lema**, o grito de guerra que aparece nas apresentações e no pódio;
  - a **música tema**, um `.mp3` de até 1 MB que toca quando o robô entra na arena (se for maior, o sistema usa só os primeiros segundos, até caber);
  - o **logotipo**, um `.gif`, `.jpg` ou `.png` de até 640 x 480 pixels e 1 MB (se for maior, o sistema reduz a imagem, mantendo a proporção, até caber).
- **Quem desenvolveu**: nome, **RM** (registro de matrícula, só números, até 20 dígitos) e
  e-mail de pelo menos uma pessoa. Use **+ Adicionar pessoa** para as outras.
- **Dados do robô**:
  - o **robô compilado**, o `.jar` gerado pelo empacotador do Robocode
    (*Robot → Package robot for upload*);
  - o **código fonte**, o arquivo `.java`.

Cada campo traz, logo abaixo do nome, as regras que ele segue (tamanhos, formatos, o que é
obrigatório). Antes de enviar, o navegador confere tudo e lista o que precisa ser corrigido, com os
campos em vermelho, sem perder o que você já preencheu.

**3. Clique em Salvar.** Pronto! Até as inscrições fecharem, você pode entrar de novo e trocar
o robô quantas vezes quiser.

<br clear="right">

> [!TIP]
> Escolha as cores do seu tanque no código do robô, com `setColors(...)`: a arena 3D usa essas cores.

---

## ⌨️ Todos os controles

Segure **`Alt`** na tela inicial para ver esta lista; nas outras telas (batalha, chave, pódio...) o mesmo `Alt` mostra as dicas da tela.

| Tecla | Ação |
|---|---|
| `I` | Tela inicial |
| `Ctrl + G` | Sorteia um novo campeonato |
| `Ctrl + S` | Abre ou fecha as inscrições |
| `Ctrl + E` | Equipes e robôs: vê, edita, adiciona e exclui robôs e equipes |
| `R` | Chaveamento (clique numa partida para selecioná-la) |
| `N` | Seleciona a próxima partida (e voa até ela) |
| `B` | Tela de versus da partida selecionada |
| `S` | Roda a partida selecionada e grava o vencedor |
| `1` / `2` | Declara o primeiro / segundo robô vencedor |
| `Ctrl + D` | Dados: relatório, arquivo, backup, restauração ou exclusão do campeonato e dos robôs |
| `Ctrl + Z` | Desfaz o último resultado |
| `M` | Mostra os robôs da partida (no fim, o campeão) |
| `X` | Exporta o código fonte dos robôs para `<pasta temporária>/robochamp-export` |
| `C` | Configurações |
| `Ctrl + Q` | Sai (a janela fica sempre em tela cheia, sem botão de fechar) |
| `+` / `-` / `0` | No chaveamento: aproxima, afasta e mostra a chave inteira |

Os controles da [batalha 3D](#4-rode-as-batalhas) e do [pódio](#5-a-cerimônia-do-pódio) estão
nos seus tutoriais.

---

## 📜 Regras do campeonato

- **Qualquer número de robôs** (dois ou mais). Todos jogam em toda rodada: ninguém avança sem
  derrotar outro robô, e quem perde vai para a repescagem. Quando sobra um robô sem par na rodada
  (o número é ímpar), ele joga um **desafio** contra o perdedor da primeira partida da rodada:
  quem vence o desafio avança, e quem perde vai para a repescagem (ou, nela, está fora). Na chave,
  essa partida aparece como `V1-3 · desafio`.
- **Com repescagem** (eliminação dupla, o padrão): quem perde na chave principal vai para a
  repescagem e só sai depois da segunda derrota. O campeão da chave principal e o da repescagem
  fazem a grande final, que decide o campeão (não há revanche).
- **Sem repescagem**: eliminação simples.
- **O tipo de batalha** é configurável (tecla `C`, aba **Batalha**):
  - **Por pontos, com N partidas:** todas as partidas são jogadas e vence quem somar mais
    pontos. Se empatar nos pontos, vence quem ganhou mais partidas.
  - **Por K.O., melhor de N partidas:** vence quem ganhar a maioria das partidas, e a batalha
    termina assim que alguém chegar lá. Por exemplo, na melhor de 5, quem ganhar 3 já leva; se
    cada um ganhar 2, a quinta partida desempata. Aqui os pontos não contam: o placar da
    partida é o número de partidas vencidas. Uma partida em que os dois robôs são destruídos
    juntos (duplo K.O.) não dá ponto nem vitória a ninguém e é refeita (se isso se repetir mais
    de 10 vezes e a batalha terminar empatada, você declara o vencedor com `1` ou `2`).
  - Os dois tipos podem discordar: um robô pode vencer mais partidas com menos pontos. A
    colocação que o próprio Robocode informa não é usada, porque pode estar errada (é calculada
    antes da última partida contar).

Os robôs são copiados para `<robocode>/robots` como `equipe.Robo.jar` antes de cada batalha.

---

## 🛠️ Para desenvolvedores
### Compilar e rodar a partir do código

É preciso o **JDK 21** e o **Maven**. JavaFX, Jetty, Hibernate, SQLite e o decodificador de MP3 são baixados pelo Maven.

```bash
./run.sh            # compila quando precisa e abre o programa
./run.sh --build    # força a compilação
./run.sh --test     # roda os testes
```

No Windows, o equivalente é o `run.bat`, com as mesmas opções. Se faltar o JDK 21, o Maven ou o Robocode, ele instala o que falta só para o usuário atual (em `%LOCALAPPDATA%\rcm-tools` e `%USERPROFILE%\robocode`), sem pedir administrador:

```bat
run.bat
run.bat --build
run.bat --test
```

ou, sem o script:

```bash
mvn package                                  # compila e roda os testes
java -jar target/RobocodeChampManager-6-all.jar
# ou
mvn javafx:run
```

Rode a partir desta pasta: as batalhas são iniciadas por `RobocodeStarter/start.sh` (ou `start.bat` no Windows).

### Gerando os instaladores

O Linux gera um pacote por distribuição (precisa de Docker); cada sistema gera o seu próprio instalador, porque o `jpackage` não faz compilação cruzada.

| Sistema | Comando | Resultado |
|---|---|---|
| Linux (precisa de Docker) | `packaging/build-linux-packages.sh` | `dist/linux/ubuntu/*.deb` (Ubuntu 24.04), `dist/linux/debian/*.deb` (Debian 13), `dist/linux/fedora/*.rpm`, `dist/linux/arch/*.pkg.tar.zst` |
| O sistema atual | `packaging/build-installer.sh` | O pacote do sistema onde roda |
| macOS | `packaging/build-installer.sh` | `dist/*.dmg` |
| Windows (precisa do WiX Toolset 3) | `packaging\build-installer.ps1` | `dist\*.exe` |

Em um Linux com Docker e o Windows do WinBoat ligado, `packaging/build-all-installers.sh` gera os pacotes de Linux e o `.exe` de uma vez (`linux` ou `windows` como argumento gera só um). O Windows é o único passo manual: o script escreve `windows-build.bat` em `~/.cache/robocode-champ-installers` e espera você abri-lo com dois cliques no Windows (**Shared** > `.cache`); ele baixa JDK 21, Maven e WiX 3 para `C:\rcm-tools` se faltarem, compila lá e devolve o `.exe` para `dist/`.

O workflow `.github/workflows/installers.yml` gera os instaladores de Linux, Windows e macOS quando uma tag `v*` é enviada (ou manualmente), e os guarda como artefatos.

> [!NOTE]
> Os instaladores não são assinados. O macOS exige a liberação em **Privacidade e Segurança**, e o Windows mostra o aviso do SmartScreen.

### Organização do código

| Onde | O quê |
|---|---|
| `src/model` | As entidades JPA |
| `src/tournament` | As regras do chaveamento (`Bracket`) e o armazenamento do campeonato |
| `src/jetty` | O servidor web e as páginas de inscrição |
| `src/utils` | Utilitários: configuração, banco de dados, batalhas... |
| `src/widgets` | Controles, janelas e cenas do programa (as arenas 3D estão em `widgets/scenes` e as músicas em `BattleAudio*.java`) |
| `RobocodeStarter/` | Versão compilada do programa que controla as batalhas do Robocode (fonte no submódulo `robocodebattlestarter`) |
| `test/` | Testes automáticos, rodados com `mvn test`: sem som e, no Linux com Xvfb e um renderizador OpenGL por software (como o Mesa llvmpipe), numa tela virtual, sem abrir janelas (`mvn test -Dgui` mostra as janelas) |

### O iniciador de batalhas

`RobocodeStarter/BattleStarter.java` é o programa que roda as batalhas. Depois de alterá-lo,
compile com:

```bash
javac --release 11 -cp "<pasta do robocode>/libs/*" -d RobocodeStarter RobocodeStarter/BattleStarter.java
```

### Atualizando da versão 3

A versão 3 guardava os dados em H2; esta usa SQLite, e o antigo ranking por "níveis" foi
trocado pelo chaveamento. Os robôs precisam ser cadastrados de novo (ou os dados copiados na
mão). Senhas antigas em texto puro continuam funcionando se forem copiadas.

---

## ⚖️ Licença

Distribuído sob a [GNU General Public License v3](LICENSE).

Feito por André Furlan ([ensismoebius@gmail.com](mailto:ensismoebius@gmail.com)).
