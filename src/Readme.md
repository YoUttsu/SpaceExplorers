### space ship game

##### `help` :
    get help to get started in the game

##### `history`:
    to see all the histories spaceship, input, shop and planets 

##### `status` :
    to get the status of your whole fleet including:
    all the ships 
    total loot available in the ship 
    and other useful stuff

#####  `shop` :
    to see the shop details and commands 

#####  `upgrade` :
    to see upgrade requirements for perticular ship levels

##### `planets` :
    see planets details ids loot difficulty etc

##### `shop sell [ItemId] [unit amount]` 
    for selling resources 
    itemId is resource id when you write shop in a terminal

##### `shop sell [spaceshipId]`
    for selling spaceship

##### `shop buy [ItemId] [Units] [ShipId]`
    for buying fuel or crew ItemId is defined when you write shop

##### `shop buy [ItemId]`
    for buying a ship

##### `upgrade [shipId]`
    for upgrading your ship if you have enough resources

##### `planets attack [PlanetId] [ship1Id] [ship2Id] [ship3Id] ... `
    to attack planets with multiple ships crew will be counted together as one gaint crew for all the ships that can reach to that planet 
    ships that could't reach the planets get removed from fleet
    if attack gets failed then all your ships are lost and if attack gets successful then you get resources but your fuel for those ships get reduced

##### `planets discover [ship1Id] [ship2Id] [ship3Id]`
    discover new planets using ships
    this requires ships to have fuel atleast 100 fuel otherwise they will get lost in space
    all ships that have fuel greater than 100 contribute to discovering planet
    for contributing ships 
    1 - > EASY difficulty planets will get discovered
    2 - > MEDIUM difficulty planets will get discovered
    3 - > HARD difficulty planets will get discovered
    4+ - > EXPERT difficulty planets will get discovered


##### flow 
    -> players given initial 1000 space rupees 
    -> players can attack initial 4 planets with after buying ships and resources from initial money
    -> now players get resources which can be used for ship upgrades or sell them for money 
    -> players can buy ships , fuel, crew, or sell resources and ships in the shop 
    -> to discover new planets players have to use fuel and spaceships 
    -> goal of the game is to get as rich as possible with strongest fleet that can take on any difficulty planet with ease

##### future ideas
    -> upgradable fleets which can increase max spaceship cap and max spacecoin storage which is currently unlimited
    -> non hostile planets as bonus when successfully looting certain amount of planets , these non hostile planets dont require any crew to attack them
    -> upgrade station and shop can require some kind of tax 
    -> allow players to name their ships with unique names and make changes in commands as well for this 
    -> in some places size of code can be reduced there is todo present there could refactor
    -> time based system to allocate ships to perticular planet or for discovery which can take certain predefined time ... ships return to fleet after completeing those missions


Note:- for testing purposes you can add high amount of money in fleet to unlock all the functionality , you can do that for resources as well
    