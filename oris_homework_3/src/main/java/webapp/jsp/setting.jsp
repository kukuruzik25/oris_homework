<html>
<head>
    <title>Settings</title>
</head>
<body>
<h1 style="color: ${cookie.get("color_cookie").value}"><Hello</h1>
<div>
    <form action="/settings" method="POST">
        <select size="3" name="color">
            <option value="red">Red</option>
            <option value="green">Green</option>
            <option value="blue">Blue</option>
            <option value="black">Black</option>
        </select>
        <input type="submit" value="Save color">
    </form>
</div>
</body>
</html>